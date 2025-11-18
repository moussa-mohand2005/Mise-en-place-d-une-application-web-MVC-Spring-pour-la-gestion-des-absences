package ma.fstt.a6.service.impl;

import ma.fstt.a6.model.Enseignant;
import ma.fstt.a6.repository.EnseignantRepository;
import ma.fstt.a6.service.EnseignantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EnseignantServiceImpl implements EnseignantService {
    
    @Autowired
    private EnseignantRepository enseignantRepository;
    
    @Override
    public List<Enseignant> getAllEnseignants() {
        return enseignantRepository.findAll();
    }
    
    @Override
    public Optional<Enseignant> getEnseignantById(Long id) {
        return enseignantRepository.findById(id);
    }
    
    @Override
    public Enseignant saveEnseignant(Enseignant enseignant) {
        return enseignantRepository.save(enseignant);
    }
    
    @Override
    public Enseignant updateEnseignant(Long id, Enseignant enseignant) {
        Optional<Enseignant> existingEnseignant = enseignantRepository.findById(id);
        if (existingEnseignant.isPresent()) {
            Enseignant enseignantToUpdate = existingEnseignant.get();
            enseignantToUpdate.setNom(enseignant.getNom());
            enseignantToUpdate.setPrenom(enseignant.getPrenom());
            enseignantToUpdate.setEmail(enseignant.getEmail());
            return enseignantRepository.save(enseignantToUpdate);
        }
        throw new RuntimeException("Enseignant not found with id: " + id);
    }
    
    @Override
    public void deleteEnseignant(Long id) {
        enseignantRepository.deleteById(id);
    }
    
    @Override
    public Optional<Enseignant> findByEmail(String email) {
        return enseignantRepository.findByEmail(email);
    }
    
    @Override
    public Optional<Enseignant> findByNomAndPrenom(String nom, String prenom) {
        return enseignantRepository.findByNomAndPrenom(nom, prenom);
    }
}

