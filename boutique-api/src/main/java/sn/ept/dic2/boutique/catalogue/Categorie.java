package sn.ept.dic2.boutique.catalogue;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import sn.ept.dic2.boutique.commun.EntiteBase;
import sn.ept.dic2.boutique.commun.Schemas;

@Entity
@Table(name = "categorie", catalog = Schemas.CATALOGUE)
public class Categorie extends EntiteBase {

    @Column(nullable = false, length = 50, unique = true)
    private String nom;

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}
