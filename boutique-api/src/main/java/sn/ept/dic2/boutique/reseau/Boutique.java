package sn.ept.dic2.boutique.reseau;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import sn.ept.dic2.boutique.commun.EntiteBase;
import sn.ept.dic2.boutique.commun.Schemas;

@Entity
@Table(name = "boutique", catalog = Schemas.RESEAU)
public class Boutique extends EntiteBase {

    @NotBlank
    @Column(nullable = false, length = 20, unique = true)
    private String code;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String nom;

    @Column(length = 25)
    private String telephone;

    // XOF, EUR...
    @Size(min = 3, max = 3)
    @Column(nullable = false, length = 3)
    private String devise;

    @Embedded
    private Adresse adresse = new Adresse();

    @Column(nullable = false)
    private boolean active = true;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getDevise() {
        return devise;
    }

    public void setDevise(String devise) {
        this.devise = devise;
    }

    public Adresse getAdresse() {
        return adresse;
    }

    public void setAdresse(Adresse adresse) {
        this.adresse = adresse;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
