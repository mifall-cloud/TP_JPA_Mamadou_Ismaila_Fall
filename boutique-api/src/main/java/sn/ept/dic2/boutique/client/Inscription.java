package sn.ept.dic2.boutique.client;

import jakarta.persistence.*;
import sn.ept.dic2.boutique.commun.EntiteBase;
import sn.ept.dic2.boutique.commun.Schemas;
import sn.ept.dic2.boutique.reseau.Boutique;

import java.time.LocalDate;

// carte de membre d'un client dans une boutique
@Entity
@Table(name = "inscription", catalog = Schemas.CLIENT,
        uniqueConstraints = @UniqueConstraint(name = "uk_inscription", columnNames = {"client_id", "boutique_id"}))
public class Inscription extends EntiteBase {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @Column(nullable = false, length = 30, unique = true)
    private String numeroCarte;

    @Column(nullable = false)
    private LocalDate dateInscription;

    protected Inscription() {
    }

    public Inscription(Client client, Boutique boutique, String numeroCarte, LocalDate dateInscription) {
        this.client = client;
        this.boutique = boutique;
        this.numeroCarte = numeroCarte;
        this.dateInscription = dateInscription;
    }

    public Client getClient() {
        return client;
    }

    public Boutique getBoutique() {
        return boutique;
    }

    public String getNumeroCarte() {
        return numeroCarte;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }
}
