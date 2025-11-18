package ma.fstt.a6.repository;

import ma.fstt.a6.model.Enseignant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {
    
    Optional<Enseignant> findByEmail(String email);
    
    Optional<Enseignant> findByNomAndPrenom(String nom, String prenom);
}

