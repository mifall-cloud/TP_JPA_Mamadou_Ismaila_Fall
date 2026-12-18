package sn.ept.dic2.boutique.reseau;

import jakarta.persistence.*;

// pas de table adresse : les colonnes vont dans boutique et client
@Embeddable
public class Adresse {

    @Column(length = 120)
    private String rue;

    @Column(length = 80)
    private String quartier;

    @Column(length = 15)
    private String codePostal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ville_id")
    private Ville ville;

    public String getRue() {
        return rue;
    }

    public void setRue(String rue) {
        this.rue = rue;
    }

    public String getQuartier() {
        return quartier;
    }

    public void setQuartier(String quartier) {
        this.quartier = quartier;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public Ville getVille() {
        return ville;
    }

    public void setVille(Ville ville) {
        this.ville = ville;
    }
}
