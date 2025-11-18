package ma.fstt.a6.service;

import ma.fstt.a6.model.Seance;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface SeanceService {
    
    List<Seance> getAllSeances();
    
    Optional<Seance> getSeanceById(Long id);
    
    Seance saveSeance(Seance seance);
    
    Seance updateSeance(Long id, Seance seance);
    
    void deleteSeance(Long id);
    
    List<Seance> getSeancesByClasse(Long idClasse);
    
    List<Seance> getSeancesByEnseignant(Long idEnseignant);
    
    List<Seance> getSeancesByDate(Date dateSeance);
    
    List<Seance> getSeancesByMatiere(String matiere);
    
    List<Seance> getSeancesByClasseAndDate(Long idClasse, Date dateSeance);
}

