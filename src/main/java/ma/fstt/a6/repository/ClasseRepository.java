package ma.fstt.a6.repository;

import ma.fstt.a6.model.Classe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClasseRepository extends JpaRepository<Classe, Long> {
    
    Optional<Classe> findByNom(String nom);
    
    Optional<Classe> findByNomAndNiveau(String nom, String niveau);
}

