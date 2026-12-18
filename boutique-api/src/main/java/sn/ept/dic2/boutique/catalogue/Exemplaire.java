package sn.ept.dic2.boutique.catalogue;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import sn.ept.dic2.boutique.commun.EntiteBase;
import sn.ept.dic2.boutique.commun.Schemas;
import sn.ept.dic2.boutique.reseau.Boutique;

// un DVD physique dans une boutique
@Entity
@Table(name = "exemplaire", catalog = Schemas.CATALOGUE,
        indexes = @Index(name = "idx_exemplaire_boutique_statut", columnList = "boutique_id, statut"))
public class Exemplaire extends EntiteBase {

    @NotBlank
    @Column(nullable = false, length = 50, unique = true)
    private String codeBarres;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR) // sans ça Hibernate crée un ENUM
    @Column(nullable = false, length = 20)
    private StatutExemplaire statut = StatutExemplaire.DISPONIBLE;

    // pas de setStatut, on passe par louer / vendre / rendre
    public void louer() {
        exigerDisponible();
        statut = StatutExemplaire.LOUE;
    }

    public void vendre() {
        exigerDisponible();
        statut = StatutExemplaire.VENDU;
    }

    public void rendre() {
        if (statut != StatutExemplaire.LOUE) {
            throw new IllegalStateException("L'exemplaire " + codeBarres + " n'est pas en location");
        }
        statut = StatutExemplaire.DISPONIBLE;
    }

    private void exigerDisponible() {
        if (statut != StatutExemplaire.DISPONIBLE) {
            throw new IllegalStateException("L'exemplaire " + codeBarres + " n'est pas disponible (" + statut + ")");
        }
    }

    public String getCodeBarres() {
        return codeBarres;
    }

    public void setCodeBarres(String codeBarres) {
        this.codeBarres = codeBarres;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public Boutique getBoutique() {
        return boutique;
    }

    public void setBoutique(Boutique boutique) {
        this.boutique = boutique;
    }

    public StatutExemplaire getStatut() {
        return statut;
    }
}
