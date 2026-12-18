package sn.ept.dic2.boutique.client;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import sn.ept.dic2.boutique.commun.EntiteBase;
import sn.ept.dic2.boutique.commun.Schemas;
import sn.ept.dic2.boutique.reseau.Adresse;
import sn.ept.dic2.boutique.reseau.Boutique;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "client", catalog = Schemas.CLIENT)
public class Client extends EntiteBase {

    @NotBlank
    @Column(nullable = false, length = 60)
    private String prenom;

    @NotBlank
    @Column(nullable = false, length = 60)
    private String nom;

    @Email
    @Column(length = 150, unique = true)
    private String email;

    @Column(length = 25)
    private String telephone;

    @Embedded
    private Adresse adresse = new Adresse();

    @Column(nullable = false)
    private boolean actif = true;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Inscription> inscriptions = new ArrayList<>();

    public Inscription inscrire(Boutique boutique, String numeroCarte, LocalDate date) {
        Inscription inscription = new Inscription(this, boutique, numeroCarte, date);
        inscriptions.add(inscription);
        return inscription;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public Adresse getAdresse() {
        return adresse;
    }

    public void setAdresse(Adresse adresse) {
        this.adresse = adresse;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    public List<Inscription> getInscriptions() {
        return inscriptions;
    }
}
