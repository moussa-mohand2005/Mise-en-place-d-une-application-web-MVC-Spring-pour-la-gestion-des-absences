package ma.fstt.a6.service.impl;

import ma.fstt.a6.model.Classe;
import ma.fstt.a6.repository.ClasseRepository;
import ma.fstt.a6.service.ClasseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClasseServiceImpl implements ClasseService {
    
    @Autowired
    private ClasseRepository classeRepository;
    
    @Override
    public List<Classe> getAllClasses() {
        return classeRepository.findAll();
    }
    
    @Override
    public Optional<Classe> getClasseById(Long id) {
        return classeRepository.findById(id);
    }
    
    @Override
    public Classe saveClasse(Classe classe) {
        return classeRepository.save(classe);
    }
    
    @Override
    public Classe updateClasse(Long id, Classe classe) {
        Optional<Classe> existingClasse = classeRepository.findById(id);
        if (existingClasse.isPresent()) {
            Classe classeToUpdate = existingClasse.get();
            classeToUpdate.setNom(classe.getNom());
            classeToUpdate.setNiveau(classe.getNiveau());
            classeToUpdate.setEnseignant(classe.getEnseignant());
            return classeRepository.save(classeToUpdate);
        }
        throw new RuntimeException("Classe not found with id: " + id);
    }
    
    @Override
    public void deleteClasse(Long id) {
        classeRepository.deleteById(id);
    }
    
    @Override
    public Optional<Classe> findByNom(String nom) {
        return classeRepository.findByNom(nom);
    }
    
    @Override
    public Optional<Classe> findByNomAndNiveau(String nom, String niveau) {
        return classeRepository.findByNomAndNiveau(nom, niveau);
    }
}

