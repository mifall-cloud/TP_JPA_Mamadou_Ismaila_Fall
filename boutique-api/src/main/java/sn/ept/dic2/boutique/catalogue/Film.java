package sn.ept.dic2.boutique.catalogue;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import sn.ept.dic2.boutique.commun.EntiteBase;
import sn.ept.dic2.boutique.commun.Schemas;

import java.util.HashSet;
import java.util.Set;

// la fiche du film, commune à toutes les boutiques
// le prix est dans Tarif et le stock dans Exemplaire
@Entity
@Table(name = "film", catalog = Schemas.CATALOGUE)
public class Film extends EntiteBase {

    @NotBlank
    @Column(nullable = false, length = 200)
    private String titre;

    @Column(length = 4000)
    private String description;

    private Integer anneeSortie;

    // en minutes
    private Integer duree;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 20)
    private Classification classification = Classification.TOUS_PUBLICS;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "langue_id", nullable = false)
    private Langue langue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "langue_originale_id")
    private Langue langueOriginale;

    @ManyToMany
    @JoinTable(name = "film_acteur", catalog = Schemas.CATALOGUE,
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "acteur_id"))
    private Set<Acteur> acteurs = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "film_categorie", catalog = Schemas.CATALOGUE,
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "categorie_id"))
    private Set<Categorie> categories = new HashSet<>();

    // remplace le SET de l'ancien modèle
    @ElementCollection
    @CollectionTable(name = "film_bonus", catalog = Schemas.CATALOGUE,
            joinColumns = @JoinColumn(name = "film_id"))
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "bonus", nullable = false, length = 30)
    private Set<Bonus> bonus = new HashSet<>();

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getAnneeSortie() {
        return anneeSortie;
    }

    public void setAnneeSortie(Integer anneeSortie) {
        this.anneeSortie = anneeSortie;
    }

    public Integer getDuree() {
        return duree;
    }

    public void setDuree(Integer duree) {
        this.duree = duree;
    }

    public Classification getClassification() {
        return classification;
    }

    public void setClassification(Classification classification) {
        this.classification = classification;
    }

    public Langue getLangue() {
        return langue;
    }

    public void setLangue(Langue langue) {
        this.langue = langue;
    }

    public Langue getLangueOriginale() {
        return langueOriginale;
    }

    public void setLangueOriginale(Langue langueOriginale) {
        this.langueOriginale = langueOriginale;
    }

    public Set<Acteur> getActeurs() {
        return acteurs;
    }

    public Set<Categorie> getCategories() {
        return categories;
    }

    public Set<Bonus> getBonus() {
        return bonus;
    }
}
