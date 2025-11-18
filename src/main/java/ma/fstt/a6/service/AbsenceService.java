package ma.fstt.a6.service;

import ma.fstt.a6.model.Absence;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface AbsenceService {
    
    List<Absence> getAllAbsences();
    
    Optional<Absence> getAbsenceById(Long id);
    
    Absence saveAbsence(Absence absence);
    
    Absence updateAbsence(Long id, Absence absence);
    
    void deleteAbsence(Long id);
    
    List<Absence> getAbsencesByEleve(Long idEleve);
    
    List<Absence> getAbsencesBySeance(Long idSeance);
    
    List<Absence> getAbsencesByJustifiee(Boolean justifiee);
    
    List<Absence> getAbsencesByEleveAndJustifiee(Long idEleve, Boolean justifiee);
    
    List<Absence> getAbsencesByDateSaisie(Date dateSaisie);
    
    List<Absence> getAbsencesByEleveAndSeance(Long idEleve, Long idSeance);
}

