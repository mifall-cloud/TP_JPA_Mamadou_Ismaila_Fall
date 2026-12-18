package sn.ept.dic2.boutique.reseau;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import sn.ept.dic2.boutique.commun.EntiteBase;
import sn.ept.dic2.boutique.commun.Schemas;

import java.time.LocalDate;

// entité et pas @ManyToMany, parce que le lien a un rôle et des dates
@Entity
@Table(name = "affectation", catalog = Schemas.RESEAU,
        uniqueConstraints = @UniqueConstraint(name = "uk_affectation", columnNames = {"employe_id", "boutique_id", "date_debut"}))
public class Affectation extends EntiteBase {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 20)
    private Role role;

    @Column(nullable = false)
    private LocalDate dateDebut;

    private LocalDate dateFin;

    protected Affectation() {
    }

    public Affectation(Employe employe, Boutique boutique, Role role, LocalDate dateDebut) {
        this.employe = employe;
        this.boutique = boutique;
        this.role = role;
        this.dateDebut = dateDebut;
    }

    public boolean estEnCoursLe(LocalDate date) {
        return !date.isBefore(dateDebut) && (dateFin == null || !date.isAfter(dateFin));
    }

    public Employe getEmploye() {
        return employe;
    }

    public Boutique getBoutique() {
        return boutique;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }
}
