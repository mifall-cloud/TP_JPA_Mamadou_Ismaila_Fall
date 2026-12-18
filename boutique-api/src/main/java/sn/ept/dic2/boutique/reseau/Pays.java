package sn.ept.dic2.boutique.reseau;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import sn.ept.dic2.boutique.commun.EntiteBase;
import sn.ept.dic2.boutique.commun.Schemas;

@Entity
@Table(name = "pays", catalog = Schemas.RESEAU)
public class Pays extends EntiteBase {

    @Column(nullable = false, length = 2, unique = true)
    private String code;

    @Column(nullable = false, length = 80)
    private String nom;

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
}
