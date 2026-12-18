package sn.ept.dic2.boutique.catalogue;

import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;
import sn.ept.dic2.boutique.commun.EntiteBase;
import sn.ept.dic2.boutique.commun.Schemas;
import sn.ept.dic2.boutique.reseau.Boutique;

import java.math.BigDecimal;

// prix d'un film dans une boutique
@Entity
@Table(name = "tarif", catalog = Schemas.CATALOGUE,
        uniqueConstraints = @UniqueConstraint(name = "uk_tarif_film_boutique", columnNames = {"film_id", "boutique_id"}))
public class Tarif extends EntiteBase {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @PositiveOrZero
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal prixLocation;

    @Column(nullable = false)
    private int dureeLocationJours = 3;

    // null si le film n'est pas à vendre
    @PositiveOrZero
    @Column(precision = 10, scale = 2)
    private BigDecimal prixVente;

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

    public BigDecimal getPrixLocation() {
        return prixLocation;
    }

    public void setPrixLocation(BigDecimal prixLocation) {
        this.prixLocation = prixLocation;
    }

    public int getDureeLocationJours() {
        return dureeLocationJours;
    }

    public void setDureeLocationJours(int dureeLocationJours) {
        this.dureeLocationJours = dureeLocationJours;
    }

    public BigDecimal getPrixVente() {
        return prixVente;
    }

    public void setPrixVente(BigDecimal prixVente) {
        this.prixVente = prixVente;
    }
}
