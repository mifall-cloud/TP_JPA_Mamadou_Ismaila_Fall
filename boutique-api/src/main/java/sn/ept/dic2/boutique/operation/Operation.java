package sn.ept.dic2.boutique.operation;

import jakarta.persistence.*;
import sn.ept.dic2.boutique.client.Client;
import sn.ept.dic2.boutique.commun.EntiteBase;
import sn.ept.dic2.boutique.commun.Schemas;
import sn.ept.dic2.boutique.reseau.Boutique;
import sn.ept.dic2.boutique.reseau.Employe;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// partie commune aux locations et aux ventes
@Entity
@Table(name = "operation", catalog = Schemas.OPERATION,
        indexes = @Index(name = "idx_operation_boutique_date", columnList = "boutique_id, date_operation"))
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Operation extends EntiteBase {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;

    // null pour un client de passage
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;

    @Column(nullable = false)
    private Instant dateOperation;

    // on garde le montant ici, le tarif peut changer après
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal montant = BigDecimal.ZERO;

    @OneToMany(mappedBy = "operation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Paiement> paiements = new ArrayList<>();

    protected Operation() {
    }

    protected Operation(Boutique boutique, Employe employe, Client client, LocalDate date) {
        if (!employe.travailleDans(boutique, date)) {
            throw new IllegalArgumentException("L'employé " + employe.getEmail()
                    + " n'est pas affecté à la boutique " + boutique.getCode());
        }
        this.boutique = boutique;
        this.employe = employe;
        this.client = client;
        this.dateOperation = Instant.now();
    }

    protected void ajouterAuMontant(BigDecimal valeur) {
        montant = montant.add(valeur);
    }

    public Paiement payer(BigDecimal somme, ModePaiement mode) {
        Paiement paiement = new Paiement(this, somme, mode);
        paiements.add(paiement);
        return paiement;
    }

    public Boutique getBoutique() {
        return boutique;
    }

    public Employe getEmploye() {
        return employe;
    }

    public Client getClient() {
        return client;
    }

    public Instant getDateOperation() {
        return dateOperation;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public List<Paiement> getPaiements() {
        return paiements;
    }
}
