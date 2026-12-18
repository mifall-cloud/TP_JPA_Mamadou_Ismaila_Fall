package sn.ept.dic2.boutique.reseau;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import sn.ept.dic2.boutique.commun.EntiteBase;
import sn.ept.dic2.boutique.commun.Schemas;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "employe", catalog = Schemas.RESEAU)
public class Employe extends EntiteBase {

    @NotBlank
    @Column(nullable = false, length = 60)
    private String prenom;

    @NotBlank
    @Column(nullable = false, length = 60)
    private String nom;

    @NotBlank
    @Email
    @Column(nullable = false, length = 150, unique = true)
    private String email;

    // hash BCrypt, jamais le mot de passe en clair
    @Column(nullable = false, length = 100)
    private String motDePasseHash;

    @Column(nullable = false)
    private boolean actif = true;

    @OneToMany(mappedBy = "employe", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Affectation> affectations = new ArrayList<>();

    public Affectation affecter(Boutique boutique, Role role, LocalDate debut) {
        Affectation affectation = new Affectation(this, boutique, role, debut);
        affectations.add(affectation);
        return affectation;
    }

    public boolean travailleDans(Boutique boutique, LocalDate date) {
        return affectations.stream()
                .anyMatch(a -> a.getBoutique().memeQue(boutique) && a.estEnCoursLe(date));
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

    public String getMotDePasseHash() {
        return motDePasseHash;
    }

    public void setMotDePasseHash(String motDePasseHash) {
        this.motDePasseHash = motDePasseHash;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    public List<Affectation> getAffectations() {
        return affectations;
    }
}
