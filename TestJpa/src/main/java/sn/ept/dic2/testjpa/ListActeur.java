package sn.ept.dic2.testjpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import sn.ept.dic2.testjpa.entities.Actor;

import java.util.List;

public class ListActeur {

    public static void main(String[] args) {
        // TestJpaPU : voir persistence.xml
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("TestJpaPU");
             EntityManager em = emf.createEntityManager()) {

            // JPQL : Actor c'est la classe, pas la table
            List<Actor> acteurs = em
                    .createQuery("SELECT a FROM Actor a ORDER BY a.lastName, a.firstName", Actor.class)
                    .getResultList();

            System.out.printf("%-5s %-15s %s%n", "ID", "PRENOM", "NOM");
            for (Actor a : acteurs) {
                System.out.printf("%-5d %-15s %s%n", a.getId(), a.getFirstName(), a.getLastName());
            }
            System.out.println("Nombre d'acteurs : " + acteurs.size());
        }
    }
}
