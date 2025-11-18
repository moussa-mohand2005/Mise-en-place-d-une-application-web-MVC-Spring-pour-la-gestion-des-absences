package ma.fstt.a6.repository;

import ma.fstt.a6.model.Absence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface AbsenceRepository extends JpaRepository<Absence, Long> {
    
    List<Absence> findByEleveIdEleve(Long idEleve);
    
    List<Absence> findBySeanceIdSeance(Long idSeance);
    
    List<Absence> findByJustifiee(Boolean justifiee);
    
    List<Absence> findByEleveIdEleveAndJustifiee(Long idEleve, Boolean justifiee);
    
    List<Absence> findByDateSaisie(Date dateSaisie);
    
    List<Absence> findByEleveIdEleveAndSeanceIdSeance(Long idEleve, Long idSeance);
}

