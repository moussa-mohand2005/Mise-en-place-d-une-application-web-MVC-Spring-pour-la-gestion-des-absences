package ma.fstt.a6.service;

import ma.fstt.a6.model.Eleve;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface EleveService {
    
    List<Eleve> getAllEleves();
    
    Optional<Eleve> getEleveById(Long id);
    
    Eleve saveEleve(Eleve eleve);
    
    Eleve updateEleve(Long id, Eleve eleve);
    
    void deleteEleve(Long id);
    
    List<Eleve> getElevesByClasse(Long idClasse);
    
    List<Eleve> findByNomAndPrenom(String nom, String prenom);
    
    Optional<Eleve> findByNomAndPrenomAndDateNaissance(String nom, String prenom, Date dateNaissance);
}

