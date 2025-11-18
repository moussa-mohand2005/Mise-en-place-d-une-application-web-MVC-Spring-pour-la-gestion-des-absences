package ma.fstt.a6.service.impl;

import ma.fstt.a6.model.Absence;
import ma.fstt.a6.repository.AbsenceRepository;
import ma.fstt.a6.service.AbsenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class AbsenceServiceImpl implements AbsenceService {
    
    @Autowired
    private AbsenceRepository absenceRepository;
    
    @Override
    public List<Absence> getAllAbsences() {
        return absenceRepository.findAll();
    }
    
    @Override
    public Optional<Absence> getAbsenceById(Long id) {
        return absenceRepository.findById(id);
    }
    
    @Override
    public Absence saveAbsence(Absence absence) {
        return absenceRepository.save(absence);
    }
    
    @Override
    public Absence updateAbsence(Long id, Absence absence) {
        Optional<Absence> existingAbsence = absenceRepository.findById(id);
        if (existingAbsence.isPresent()) {
            Absence absenceToUpdate = existingAbsence.get();
            absenceToUpdate.setMotif(absence.getMotif());
            absenceToUpdate.setJustifiee(absence.getJustifiee());
            absenceToUpdate.setDateSaisie(absence.getDateSaisie());
            absenceToUpdate.setEleve(absence.getEleve());
            absenceToUpdate.setSeance(absence.getSeance());
            return absenceRepository.save(absenceToUpdate);
        }
        throw new RuntimeException("Absence not found with id: " + id);
    }
    
    @Override
    public void deleteAbsence(Long id) {
        absenceRepository.deleteById(id);
    }
    
    @Override
    public List<Absence> getAbsencesByEleve(Long idEleve) {
        return absenceRepository.findByEleveIdEleve(idEleve);
    }
    
    @Override
    public List<Absence> getAbsencesBySeance(Long idSeance) {
        return absenceRepository.findBySeanceIdSeance(idSeance);
    }
    
    @Override
    public List<Absence> getAbsencesByJustifiee(Boolean justifiee) {
        return absenceRepository.findByJustifiee(justifiee);
    }
    
    @Override
    public List<Absence> getAbsencesByEleveAndJustifiee(Long idEleve, Boolean justifiee) {
        return absenceRepository.findByEleveIdEleveAndJustifiee(idEleve, justifiee);
    }
    
    @Override
    public List<Absence> getAbsencesByDateSaisie(Date dateSaisie) {
        return absenceRepository.findByDateSaisie(dateSaisie);
    }
    
    @Override
    public List<Absence> getAbsencesByEleveAndSeance(Long idEleve, Long idSeance) {
        return absenceRepository.findByEleveIdEleveAndSeanceIdSeance(idEleve, idSeance);
    }
}

