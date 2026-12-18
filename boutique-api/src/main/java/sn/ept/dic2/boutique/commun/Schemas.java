package sn.ept.dic2.boutique.commun;

// avec MySQL un schéma = une base, donc on utilise "catalog" dans @Table
public final class Schemas {

    public static final String RESEAU = "dvd_reseau";
    public static final String CATALOGUE = "dvd_catalogue";
    public static final String CLIENT = "dvd_client";
    public static final String OPERATION = "dvd_operation";

    private Schemas() {
    }
}
