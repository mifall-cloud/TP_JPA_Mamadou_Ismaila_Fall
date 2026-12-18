package sn.ept.dic2.boutique.operation;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import sn.ept.dic2.boutique.catalogue.Exemplaire;
import sn.ept.dic2.boutique.client.Client;
import sn.ept.dic2.boutique.commun.Schemas;
import sn.ept.dic2.boutique.reseau.Boutique;
import sn.ept.dic2.boutique.reseau.Employe;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vente", catalog = Schemas.OPERATION)
public class Vente extends Operation {

    @OneToMany(mappedBy = "vente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LigneVente> lignes = new ArrayList<>();

    protected Vente() {
    }

    public Vente(Boutique boutique, Employe employe, Client client, LocalDate date) {
        super(boutique, employe, client, date);
    }

    public LigneVente ajouter(Exemplaire exemplaire, BigDecimal prix) {
        if (!exemplaire.getBoutique().memeQue(getBoutique())) {
            throw new IllegalArgumentException("L'exemplaire " + exemplaire.getCodeBarres()
                    + " n'est pas dans la boutique " + getBoutique().getCode());
        }
        exemplaire.vendre();
        LigneVente ligne = new LigneVente(this, exemplaire, prix);
        lignes.add(ligne);
        ajouterAuMontant(prix);
        return ligne;
    }

    public List<LigneVente> getLignes() {
        return lignes;
    }
}
