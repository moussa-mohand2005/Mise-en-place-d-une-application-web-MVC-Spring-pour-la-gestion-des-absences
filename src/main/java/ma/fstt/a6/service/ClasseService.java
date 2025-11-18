package ma.fstt.a6.service;

import ma.fstt.a6.model.Classe;

import java.util.List;
import java.util.Optional;

public interface ClasseService {
    
    List<Classe> getAllClasses();
    
    Optional<Classe> getClasseById(Long id);
    
    Classe saveClasse(Classe classe);
    
    Classe updateClasse(Long id, Classe classe);
    
    void deleteClasse(Long id);
    
    Optional<Classe> findByNom(String nom);
    
    Optional<Classe> findByNomAndNiveau(String nom, String niveau);
}

