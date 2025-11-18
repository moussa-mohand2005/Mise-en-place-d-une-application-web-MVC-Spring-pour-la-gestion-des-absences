package ma.fstt.a6.service.impl;

import ma.fstt.a6.model.Seance;
import ma.fstt.a6.repository.SeanceRepository;
import ma.fstt.a6.service.SeanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class SeanceServiceImpl implements SeanceService {
    
    @Autowired
    private SeanceRepository seanceRepository;
    
    @Override
    public List<Seance> getAllSeances() {
        return seanceRepository.findAll();
    }
    
    @Override
    public Optional<Seance> getSeanceById(Long id) {
        return seanceRepository.findById(id);
    }
    
    @Override
    public Seance saveSeance(Seance seance) {
        return seanceRepository.save(seance);
    }
    
    @Override
    public Seance updateSeance(Long id, Seance seance) {
        Optional<Seance> existingSeance = seanceRepository.findById(id);
        if (existingSeance.isPresent()) {
            Seance seanceToUpdate = existingSeance.get();
            seanceToUpdate.setDateSeance(seance.getDateSeance());
            seanceToUpdate.setHeureDebut(seance.getHeureDebut());
            seanceToUpdate.setHeureFin(seance.getHeureFin());
            seanceToUpdate.setMatiere(seance.getMatiere());
            seanceToUpdate.setClasse(seance.getClasse());
            seanceToUpdate.setEnseignant(seance.getEnseignant());
            return seanceRepository.save(seanceToUpdate);
        }
        throw new RuntimeException("Seance not found with id: " + id);
    }
    
    @Override
    public void deleteSeance(Long id) {
        seanceRepository.deleteById(id);
    }
    
    @Override
    public List<Seance> getSeancesByClasse(Long idClasse) {
        return seanceRepository.findByClasseIdClasse(idClasse);
    }
    
    @Override
    public List<Seance> getSeancesByEnseignant(Long idEnseignant) {
        return seanceRepository.findByEnseignantIdEnseignant(idEnseignant);
    }
    
    @Override
    public List<Seance> getSeancesByDate(Date dateSeance) {
        return seanceRepository.findByDateSeance(dateSeance);
    }
    
    @Override
    public List<Seance> getSeancesByMatiere(String matiere) {
        return seanceRepository.findByMatiere(matiere);
    }
    
    @Override
    public List<Seance> getSeancesByClasseAndDate(Long idClasse, Date dateSeance) {
        return seanceRepository.findByClasseIdClasseAndDateSeance(idClasse, dateSeance);
    }
}

