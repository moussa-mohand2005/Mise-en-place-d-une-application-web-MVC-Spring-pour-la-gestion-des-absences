package ma.fstt.a6.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Table(name = "absence")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Absence {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_absence")
    private Long idAbsence;
    
    @Column(name = "motif", columnDefinition = "TEXT")
    private String motif;
    
    @Column(name = "justifiee", nullable = false)
    private Boolean justifiee;
    
    @Column(name = "date_saisie", nullable = false)
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateSaisie;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_eleve", nullable = false)
    private Eleve eleve;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_seance", nullable = false)
    private Seance seance;
}

