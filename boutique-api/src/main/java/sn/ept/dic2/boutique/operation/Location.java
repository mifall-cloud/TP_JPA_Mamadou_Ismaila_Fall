package sn.ept.dic2.boutique.operation;

import jakarta.persistence.*;
import sn.ept.dic2.boutique.catalogue.Exemplaire;
import sn.ept.dic2.boutique.catalogue.Tarif;
import sn.ept.dic2.boutique.client.Client;
import sn.ept.dic2.boutique.commun.Schemas;
import sn.ept.dic2.boutique.reseau.Employe;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "location", catalog = Schemas.OPERATION)
public class Location extends Operation {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "exemplaire_id", nullable = false)
    private Exemplaire exemplaire;

    @Column(nullable = false)
    private LocalDate dateDebut;

    @Column(nullable = false)
    private LocalDate dateRetourPrevue;

    // null tant que le DVD n'est pas rendu
    private LocalDate dateRetour;

    protected Location() {
    }

    public Location(Exemplaire exemplaire, Client client, Employe employe, Tarif tarif, LocalDate dateDebut) {
        super(exemplaire.getBoutique(), employe, Objects.requireNonNull(client, "client obligatoire"), dateDebut);
        if (!tarif.getFilm().memeQue(exemplaire.getFilm()) || !tarif.getBoutique().memeQue(exemplaire.getBoutique())) {
            throw new IllegalArgumentException("Ce tarif ne correspond pas à l'exemplaire");
        }
        exemplaire.louer();
        this.exemplaire = exemplaire;
        this.dateDebut = dateDebut;
        this.dateRetourPrevue = dateDebut.plusDays(tarif.getDureeLocationJours());
        ajouterAuMontant(tarif.getPrixLocation());
    }

    public void rendre(LocalDate date) {
        exemplaire.rendre();
        dateRetour = date;
    }

    public Exemplaire getExemplaire() {
        return exemplaire;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public LocalDate getDateRetourPrevue() {
        return dateRetourPrevue;
    }

    public LocalDate getDateRetour() {
        return dateRetour;
    }
}
