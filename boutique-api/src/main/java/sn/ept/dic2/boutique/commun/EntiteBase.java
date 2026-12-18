package sn.ept.dic2.boutique.commun;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

// colonnes communes à toutes les tables
@MappedSuperclass
public abstract class EntiteBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // évite que deux vendeurs modifient la même ligne en même temps
    @Version
    private Long version;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant creeLe;

    @UpdateTimestamp
    @Column(nullable = false)
    private Instant modifieLe;

    // compare les id, car == ne marche pas entre deux sessions
    public boolean memeQue(EntiteBase autre) {
        return this == autre || (autre != null && id != null && id.equals(autre.getId()));
    }

    public Long getId() {
        return id;
    }

    public Long getVersion() {
        return version;
    }

    public Instant getCreeLe() {
        return creeLe;
    }

    public Instant getModifieLe() {
        return modifieLe;
    }
}
