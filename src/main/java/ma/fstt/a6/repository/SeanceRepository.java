package ma.fstt.a6.repository;

import ma.fstt.a6.model.Seance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface SeanceRepository extends JpaRepository<Seance, Long> {
    
    List<Seance> findByClasseIdClasse(Long idClasse);
    
    List<Seance> findByEnseignantIdEnseignant(Long idEnseignant);
    
    List<Seance> findByDateSeance(Date dateSeance);
    
    List<Seance> findByMatiere(String matiere);
    
    List<Seance> findByClasseIdClasseAndDateSeance(Long idClasse, Date dateSeance);
}

