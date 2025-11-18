package ma.fstt.a6.service.impl;

import ma.fstt.a6.model.Eleve;
import ma.fstt.a6.repository.EleveRepository;
import ma.fstt.a6.service.EleveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class EleveServiceImpl implements EleveService {
    
    @Autowired
    private EleveRepository eleveRepository;
    
    @Override
    public List<Eleve> getAllEleves() {
        return eleveRepository.findAll();
    }
    
    @Override
    public Optional<Eleve> getEleveById(Long id) {
        return eleveRepository.findById(id);
    }
    
    @Override
    public Eleve saveEleve(Eleve eleve) {
        return eleveRepository.save(eleve);
    }
    
    @Override
    public Eleve updateEleve(Long id, Eleve eleve) {
        Optional<Eleve> existingEleve = eleveRepository.findById(id);
        if (existingEleve.isPresent()) {
            Eleve eleveToUpdate = existingEleve.get();
            eleveToUpdate.setNom(eleve.getNom());
            eleveToUpdate.setPrenom(eleve.getPrenom());
            eleveToUpdate.setDateNaissance(eleve.getDateNaissance());
            eleveToUpdate.setClasse(eleve.getClasse());
            return eleveRepository.save(eleveToUpdate);
        }
        throw new RuntimeException("Eleve not found with id: " + id);
    }
    
    @Override
    public void deleteEleve(Long id) {
        eleveRepository.deleteById(id);
    }
    
    @Override
    public List<Eleve> getElevesByClasse(Long idClasse) {
        return eleveRepository.findByClasseIdClasse(idClasse);
    }
    
    @Override
    public List<Eleve> findByNomAndPrenom(String nom, String prenom) {
        return eleveRepository.findByNomAndPrenom(nom, prenom);
    }
    
    @Override
    public Optional<Eleve> findByNomAndPrenomAndDateNaissance(String nom, String prenom, Date dateNaissance) {
        return eleveRepository.findByNomAndPrenomAndDateNaissance(nom, prenom, dateNaissance);
    }
}

