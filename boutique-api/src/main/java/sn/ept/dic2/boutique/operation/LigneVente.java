package sn.ept.dic2.boutique.operation;

import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;
import sn.ept.dic2.boutique.catalogue.Exemplaire;
import sn.ept.dic2.boutique.commun.EntiteBase;
import sn.ept.dic2.boutique.commun.Schemas;

import java.math.BigDecimal;

@Entity
@Table(name = "ligne_vente", catalog = Schemas.OPERATION)
public class LigneVente extends EntiteBase {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vente_id", nullable = false)
    private Vente vente;

    // unique : un DVD est vendu une seule fois
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "exemplaire_id", nullable = false, unique = true)
    private Exemplaire exemplaire;

    @PositiveOrZero
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal prix;

    protected LigneVente() {
    }

    LigneVente(Vente vente, Exemplaire exemplaire, BigDecimal prix) {
        this.vente = vente;
        this.exemplaire = exemplaire;
        this.prix = prix;
    }

    public Vente getVente() {
        return vente;
    }

    public Exemplaire getExemplaire() {
        return exemplaire;
    }

    public BigDecimal getPrix() {
        return prix;
    }
}
