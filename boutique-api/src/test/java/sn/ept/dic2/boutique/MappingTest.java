package sn.ept.dic2.boutique;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import sn.ept.dic2.boutique.catalogue.*;
import sn.ept.dic2.boutique.client.Client;
import sn.ept.dic2.boutique.operation.Location;
import sn.ept.dic2.boutique.operation.ModePaiement;
import sn.ept.dic2.boutique.operation.Operation;
import sn.ept.dic2.boutique.operation.Vente;
import sn.ept.dic2.boutique.reseau.Boutique;
import sn.ept.dic2.boutique.reseau.Employe;
import sn.ept.dic2.boutique.reseau.Role;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// il faut que le conteneur MySQL tourne
// @Transactional annule tout à la fin de chaque test
@SpringBootTest
@Transactional
class MappingTest {

    private static final LocalDate JOUR = LocalDate.of(2026, 12, 18);

    @Autowired
    private EntityManager em;

    private Boutique dakar;
    private Boutique thies;
    private Film film;
    private Employe awa;
    private Client client;

    @BeforeEach
    void preparer() {
        dakar = boutique("TEST-DKR", "Dakar");
        thies = boutique("TEST-THS", "Thiès");

        Langue langue = new Langue();
        langue.setNom("Langue de test");
        em.persist(langue);

        film = new Film();
        film.setTitre("Film de test");
        film.setLangue(langue);
        film.getBonus().add(Bonus.COULISSES);
        em.persist(film);

        awa = new Employe();
        awa.setPrenom("Awa");
        awa.setNom("Test");
        awa.setEmail("awa@test.sn");
        awa.setMotDePasseHash("hash-de-test");
        awa.affecter(dakar, Role.GERANT, JOUR.minusYears(1));
        em.persist(awa);

        client = new Client();
        client.setPrenom("Moussa");
        client.setNom("Test");
        client.setEmail("moussa@test.sn");
        em.persist(client);
    }

    @Test
    void unClientPeutEtreInscritDansPlusieursBoutiques() {
        client.inscrire(dakar, "TEST-1", JOUR);
        client.inscrire(thies, "TEST-2", JOUR);
        em.flush();
        em.clear();

        assertEquals(2, em.find(Client.class, client.getId()).getInscriptions().size());
    }

    @Test
    void chaqueBoutiqueASonPrix() {
        tarif(dakar, "1000");
        tarif(thies, "700");
        em.flush();

        BigDecimal prixThies = em.createQuery(
                        "SELECT t.prixLocation FROM Tarif t WHERE t.film = :film AND t.boutique = :boutique", BigDecimal.class)
                .setParameter("film", film)
                .setParameter("boutique", thies)
                .getSingleResult();
        assertEquals(0, new BigDecimal("700").compareTo(prixThies));
    }

    @Test
    void unExemplaireLoueNePeutPasEtreLoueUneDeuxiemeFois() {
        Tarif tarif = tarif(dakar, "1000");
        Exemplaire dvd = exemplaire(dakar, "TEST-DVD-1");

        Location location = new Location(dvd, client, awa, tarif, JOUR);
        location.payer(new BigDecimal("1000"), ModePaiement.MOBILE_MONEY);
        em.persist(location);
        em.flush();

        assertEquals(StatutExemplaire.LOUE, dvd.getStatut());
        assertThrows(IllegalStateException.class, () -> new Location(dvd, client, awa, tarif, JOUR));

        location.rendre(JOUR.plusDays(2));
        assertEquals(StatutExemplaire.DISPONIBLE, dvd.getStatut());
    }

    @Test
    void unEmployeNeTravaillePasDansUneBoutiqueOuIlNestPasAffecte() {
        Tarif tarif = tarif(thies, "700");
        Exemplaire dvd = exemplaire(thies, "TEST-DVD-2");

        assertThrows(IllegalArgumentException.class, () -> new Location(dvd, client, awa, tarif, JOUR));
    }

    @Test
    void locationsEtVentesSontDesOperations() {
        Tarif tarif = tarif(dakar, "1000");
        em.persist(new Location(exemplaire(dakar, "TEST-DVD-3"), client, awa, tarif, JOUR));

        Vente vente = new Vente(dakar, awa, null, JOUR);
        vente.ajouter(exemplaire(dakar, "TEST-DVD-4"), new BigDecimal("5000"));
        vente.ajouter(exemplaire(dakar, "TEST-DVD-5"), new BigDecimal("4500"));
        em.persist(vente);
        em.flush();
        em.clear();

        // ramène à la fois les locations et les ventes
        List<Operation> operations = em.createQuery(
                        "SELECT o FROM Operation o WHERE o.boutique.id = :id ORDER BY o.montant", Operation.class)
                .setParameter("id", dakar.getId())
                .getResultList();
        assertEquals(2, operations.size());
        assertEquals(0, new BigDecimal("9500").compareTo(operations.get(1).getMontant()));
    }

    private Boutique boutique(String code, String nom) {
        Boutique b = new Boutique();
        b.setCode(code);
        b.setNom(nom);
        b.setDevise("XOF");
        em.persist(b);
        return b;
    }

    private Tarif tarif(Boutique boutique, String prix) {
        Tarif t = new Tarif();
        t.setFilm(film);
        t.setBoutique(boutique);
        t.setPrixLocation(new BigDecimal(prix));
        em.persist(t);
        return t;
    }

    private Exemplaire exemplaire(Boutique boutique, String codeBarres) {
        Exemplaire e = new Exemplaire();
        e.setFilm(film);
        e.setBoutique(boutique);
        e.setCodeBarres(codeBarres);
        em.persist(e);
        return e;
    }
}
