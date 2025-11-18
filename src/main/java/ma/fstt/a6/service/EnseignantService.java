package ma.fstt.a6.service;

import ma.fstt.a6.model.Enseignant;

import java.util.List;
import java.util.Optional;

public interface EnseignantService {
    
    List<Enseignant> getAllEnseignants();
    
    Optional<Enseignant> getEnseignantById(Long id);
    
    Enseignant saveEnseignant(Enseignant enseignant);
    
    Enseignant updateEnseignant(Long id, Enseignant enseignant);
    
    void deleteEnseignant(Long id);
    
    Optional<Enseignant> findByEmail(String email);
    
    Optional<Enseignant> findByNomAndPrenom(String nom, String prenom);
}

