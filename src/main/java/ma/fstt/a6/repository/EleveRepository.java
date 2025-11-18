package ma.fstt.a6.repository;

import ma.fstt.a6.model.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EleveRepository extends JpaRepository<Eleve, Long> {
    
    List<Eleve> findByClasseIdClasse(Long idClasse);
    
    List<Eleve> findByNomAndPrenom(String nom, String prenom);
    
    Optional<Eleve> findByNomAndPrenomAndDateNaissance(String nom, String prenom, java.util.Date dateNaissance);
}

