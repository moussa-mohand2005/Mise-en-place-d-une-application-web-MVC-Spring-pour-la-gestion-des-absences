package ma.fstt.a6.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.sql.Time;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "seance")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seance {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_seance")
    private Long idSeance;
    
    @Column(name = "date_seance", nullable = false)
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateSeance;
    
    @Column(name = "heure_debut", nullable = false)
    @DateTimeFormat(pattern = "HH:mm")
    private Time heureDebut;
    
    @Column(name = "heure_fin", nullable = false)
    @DateTimeFormat(pattern = "HH:mm")
    private Time heureFin;
    
    @Column(name = "matiere", nullable = false)
    private String matiere;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_classe", nullable = false)
    private Classe classe;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_enseignant", nullable = false)
    private Enseignant enseignant;
    
    @OneToMany(mappedBy = "seance", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Absence> absences;
}

