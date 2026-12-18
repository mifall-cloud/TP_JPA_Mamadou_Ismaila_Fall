# 📄 Rapport : projet JEE / JPA

**Mamadou Ismaila Fall**, DIC2 GIT, École Polytechnique de Thiès
Enseignant : Dr Samba SIDIBE, 2026/2027

Ce que j'ai utilisé : MySQL 8.4 (dans Docker), Java 21, Hibernate 7.4, Spring Boot 4.2.

**Sommaire**

- [Partie I : récupérer les données](#partie-i--récupérer-les-données)
- [Partie II : gérer plusieurs boutiques](#partie-ii--gérer-plusieurs-boutiques)
- [Conclusion](#conclusion)

---

## Partie I : récupérer les données

### I-1) Restaurer la base

La sauvegarde est en 2 fichiers. Le premier crée les schémas, les tables, les vues et les triggers. Le deuxième met les données. Il faut donc respecter cet ordre.

```
docker compose up -d
docker exec -it mysql-tp bash -c "mysql -u root -p < /sql/01_schema.sql"
docker exec -it mysql-tp bash -c "mysql -u root -p < /sql/02_data.sql"
```

C'est la même commande que dans l'énoncé, sauf que MySQL tourne dans un conteneur.

Pour vérifier, j'ai compté les lignes :

| Table | Lignes |
|---|---|
| `stock.film` | 1000 |
| `stock.actor` | 200 |
| `client.customer` | 599 |
| `boutique.rental` | 16044 |
| `boutique.payment` | 16044 |

Les 3 schémas sont bien là : `client`, `boutique` et `stock`. Avec MySQL, un schéma et une base de données c'est la même chose.

### I-2) Insérer un nouveau film

J'ai ajouté « La Noire de... » d'Ousmane Sembène. Le script complet est dans [`sql/03_nouveau_film.sql`](sql/03_nouveau_film.sql).

```sql
INSERT INTO stock.film (title, description, release_year, language_id, rental_duration,
                        rental_rate, length, replacement_cost, rating, special_features)
VALUES ('LA NOIRE DE...', 'Un film d''Ousmane Sembène sur une jeune Sénégalaise partie travailler à Antibes',
        1966, (SELECT language_id FROM stock.language WHERE name = 'French'),
        5, 2.99, 65, 14.99, 'PG', 'Trailers,Commentaries');
```

Je n'ai pas donné `film_id` : il est en `AUTO_INCREMENT`, et MySQL a mis 1001.

### I-3) Pourquoi le film est aussi dans `film_list` et `film_text` ?

Je l'ai inséré seulement dans `film`, mais on le retrouve dans les deux autres. Ce n'est pas pour la même raison.

**`film_text` : à cause d'un trigger**

`film_text` est une vraie table. Le trigger `ins_film` se déclenche après chaque insertion dans `film` et recopie 3 colonnes :

```sql
CREATE TRIGGER stock.ins_film AFTER INSERT ON stock.film FOR EACH ROW BEGIN
    INSERT INTO stock.film_text (film_id, title, description)
        VALUES (new.film_id, new.title, new.description);
END
```

Le film existe donc en double. Cette table a un index `FULLTEXT`, elle sert à chercher des mots dans les titres et les descriptions.

**`film_list` : parce que c'est une vue**

Une vue ne stocke rien, c'est juste une requête enregistrée. Quand on fait un `SELECT` sur `film_list`, MySQL relit la table `film` à ce moment-là. Le nouveau film y est donc tout de suite.

**Une remarque sur le résultat**

| FID | title | category | actors |
|---|---|---|---|
| 1001 | LA NOIRE DE... | NULL | NULL |

`category` et `actors` sont à `NULL` parce que je n'ai pas lié le film à une catégorie ni à des acteurs. Il s'affiche quand même grâce aux `LEFT JOIN` de la vue. Avec un `INNER JOIN`, il n'apparaîtrait pas.

### I-4) Le projet TestJpa

📁 Code : [`TestJpa/`](TestJpa)

C'est un projet Maven avec seulement 2 dépendances : Hibernate (l'implémentation de JPA) et le pilote MySQL. Il y a une entité par table, donc 16 entités.

Je n'ai pas utilisé l'assistant d'IntelliJ : les entités ont été écrites à partir de `01_schema.sql`, une classe par table, puis testées en lecture sur toutes les tables.

Les points importants du mapping :

- **`catalog` et pas `schema`.** Pour MySQL, Hibernate attend `@Table(name = "actor", catalog = "stock")`. J'ai testé avec `schema = "stock"` : il l'ignore et cherche la table dans la base de l'URL de connexion.
- **Les clés étrangères deviennent des objets.** `film.language_id` devient un attribut `Language language` avec `@ManyToOne`. Je les ai mises en `LAZY` pour ne charger l'objet lié que si on en a besoin.
- **`film_actor` et `film_category` ont une clé composée.** Elles ont leur propre colonne `last_update`, donc ce sont des entités avec un `@EmbeddedId`.
- **`last_update` est en lecture seule**, car c'est MySQL qui la remplit.
- **`address.location` n'est pas mappée.** Elle est de type `GEOMETRY`, il faudrait ajouter `hibernate-spatial`.

La connexion est dans `persistence.xml`, avec `hbm2ddl.auto = none` : la base existe déjà, Hibernate ne doit pas y toucher.

### I-5) ListActeur

```java
try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("TestJpaPU");
     EntityManager em = emf.createEntityManager()) {

    List<Actor> acteurs = em
            .createQuery("SELECT a FROM Actor a ORDER BY a.lastName, a.firstName", Actor.class)
            .getResultList();
    ...
}
```

`EntityManager` est l'objet qui parle avec la base. La requête est en JPQL : `Actor` c'est la classe Java, pas la table. Hibernate la traduit ensuite en SQL.

Pour lancer (dans `TestJpa`) :

```
.\mvnw compile exec:java
```

Résultat (début et fin) :

```
ID    PRENOM          NOM
58    CHRISTIAN       AKROYD
182   DEBBIE          AKROYD
92    KIRSTEN         AKROYD
...
186   JULIA           ZELLWEGER
85    MINNIE          ZELLWEGER
Nombre d'acteurs : 200
```

On retrouve bien les 200 acteurs de la base.

---

## Partie II : gérer plusieurs boutiques

### II-1) Les limites du modèle existant

Le modèle a été pensé pour une petite boutique. J'ai vérifié certaines limites directement sur la base avec [`sql/04_limites.sql`](sql/04_limites.sql).

**1. Un client appartient à une seule boutique**

Chaque client a un seul `store_id`, et il est obligatoire. Pour aller dans 2 boutiques, il faut créer 2 fiches. Et comme `email` n'est pas unique, MySQL accepte le doublon (testé).

**2. Un employé aussi**

`staff.store_id` ne permet qu'une boutique, et il n'y a pas de rôle. En plus, `store.manager_staff_id` est `UNIQUE` : une personne ne peut pas gérer 2 boutiques.

**3. `store` et `staff` dépendent l'un de l'autre**

Une boutique pointe vers son gérant et le gérant pointe vers sa boutique. Pour créer ces tables, le script est obligé d'ajouter une clé étrangère après coup avec un `ALTER TABLE`.

**4. Le prix est le même partout**

`rental_rate` est dans `film`. Une boutique de Dakar et une de Thiès ne peuvent pas avoir des prix différents. Il n'y a pas de devise non plus.

**5. On ne peut pas vendre**

L'énoncé parle d'une boutique de vente de DVD, mais il n'y a que `rental`. Aucune table pour les ventes.

**6. Rien ne vérifie la cohérence entre les boutiques**

Sur 16044 locations, **7981 ont été faites par un employé d'une autre boutique** que celle du DVD.

**7. Le même DVD peut être loué 2 fois en même temps**

J'ai loué l'exemplaire 1 à deux clients sans retour entre les deux, et MySQL a accepté.

**8. Les identifiants sont trop petits**

| Colonne | Type | Maximum |
|---|---|---|
| `store_id`, `staff_id` | `TINYINT UNSIGNED` | 255 |
| `payment_id`, `customer_id` | `SMALLINT UNSIGNED` | 65 535 |

`payment_id` est déjà à 16049 avec 2 boutiques. Avec plusieurs boutiques, ça va vite bloquer.

**9. Des règles cachées dans la base, et qui ont des bugs**

- `inventory_in_stock()` ne marche pas : elle cherche `stock.rental` alors que la table est dans `boutique`.
- Si un film n'a pas de description et qu'on l'ajoute après, `film_text` n'est pas mis à jour. Dans le trigger `upd_film`, `NULL != 'texte'` donne `NULL`, donc la condition est fausse.

Avec Spring Boot, c'est mieux de mettre ces règles dans le code Java, où on peut les tester.

**10. La sécurité**

Les mots de passe sont en SHA-1 sans sel. Celui de Mike est `12345`, on le retrouve directement avec `SHA1('12345')`.

**11. Des types propres à MySQL**

`ENUM`, `SET` et `GEOMETRY` se mappent mal avec JPA. Par exemple `'PG-13'` ne peut pas être un nom d'enum Java.

### II-2) Ma solution

📁 Code : [`boutique-api/`](boutique-api)

Je suis reparti de zéro avec 4 schémas :

| Schéma | Ce qu'il contient |
|---|---|
| `dvd_reseau` | boutiques, employés, affectations, villes, pays |
| `dvd_catalogue` | films, acteurs, catégories, tarifs, exemplaires |
| `dvd_client` | clients, inscriptions |
| `dvd_operation` | locations, ventes, paiements |

L'idée principale : **ce qui est commun à tout le réseau est séparé de ce qui est propre à une boutique**. La fiche d'un film est commune, mais son prix et ses DVD sont par boutique. Pour ouvrir une nouvelle boutique, on ajoute une ligne dans `boutique`.

**Comment chaque limite est réglée**

| Limite | Solution |
|---|---|
| Client dans une seule boutique | `Inscription` relie un client à plusieurs boutiques, et l'email est unique |
| Employé dans une seule boutique | `Affectation` relie un employé à plusieurs boutiques, avec un rôle et des dates |
| `store` et `staff` qui se pointent | Le gérant est une affectation avec le rôle `GERANT` |
| Prix unique | `Tarif` : un prix par film et par boutique, avec une devise par boutique |
| Pas de vente | `Vente` et `LigneVente` |
| Employé d'une autre boutique | La location est refusée si l'employé n'est pas affecté à la boutique |
| DVD loué 2 fois | `Exemplaire` a un statut, et `louer()` refuse s'il n'est pas disponible |
| Identifiants trop petits | `Long` en Java, donc `BIGINT` en base |
| Triggers et procédures | Les règles sont dans les entités, avec des tests |
| SHA-1 | Le champ est prévu pour un hash BCrypt |
| `ENUM` et `SET` | Enums Java stockés en `VARCHAR`, et une table `film_bonus` pour remplacer le `SET` |

**Les choix de mapping**

- **`@MappedSuperclass`** : `EntiteBase` contient `id`, `version`, `creeLe` et `modifieLe`. Toutes les entités en héritent, donc je ne répète pas ces colonnes. Elle n'a pas de table à elle.
- **`@Version`** : si deux vendeurs modifient le même exemplaire en même temps, le deuxième est refusé (verrou optimiste).
- **`@Embeddable`** : `Adresse` n'existe pas toute seule, ses colonnes vont directement dans `boutique` et `client`.
- **Héritage `JOINED`** : `Location` et `Vente` héritent de `Operation`. Les colonnes communes (boutique, employé, client, montant) sont dans `operation`. Un paiement pointe vers une opération, peu importe si c'est une location ou une vente.
- **`@ManyToMany` ou entité ?** Film et acteur : simple lien, donc `@ManyToMany`. Employé et boutique : le lien a un rôle et des dates, donc c'est une entité (`Affectation`).
- **`@Enumerated(EnumType.STRING)`** : on stocke le nom et pas le numéro. Si on change l'ordre des valeurs, les données restent bonnes.

**Les tests**

[`MappingTest`](boutique-api/src/test/java/sn/ept/dic2/boutique/MappingTest.java) vérifie 5 cas sur la vraie base : client dans 2 boutiques, prix par boutique, double location refusée, employé non affecté refusé, et locations et ventes lues ensemble. Tout passe :

```
Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Le sixième vérifie juste que l'application démarre.

**Ce qui n'est pas fait** : l'API REST, la connexion des utilisateurs et la partie Angular. La question demande le projet et le mapping, c'est la base pour la suite.

### II-3) Générer les schémas

Dans `application.properties` :

```properties
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.hbm2ddl.create_namespaces=true
```

La première ligne demande à Hibernate de créer les tables qui manquent. La deuxième lui demande de créer aussi les schémas. `dvd_reseau` est créé par l'URL de connexion (`createDatabaseIfNotExist=true`), car il faut déjà une base pour se connecter.

Pour lancer (dans `boutique-api`) :

```
.\mvnw spring-boot:run
```

Extrait de ce qu'Hibernate affiche :

```sql
create database dvd_catalogue

create table dvd_catalogue.exemplaire (
    id bigint not null auto_increment,
    ...
    code_barres varchar(50) not null,
    statut varchar(20) not null check ((statut in ('DISPONIBLE','LOUE','VENDU','HORS_SERVICE'))),
    boutique_id bigint not null,
    film_id bigint not null,
    primary key (id)
) engine=InnoDB
```

Au total : **4 schémas et 21 tables**, sans écrire une ligne de SQL. L'application s'arrête toute seule après, c'est normal : il n'y a pas encore de partie web.

`ddl-auto=update` est pratique pour développer. En production, il vaut mieux un outil de migration comme Flyway.

### II-4) Le schéma

J'ai utilisé Graphviz au lieu de MySQL Workbench. Le diagramme est fait à partir des tables réellement créées dans MySQL.

![Schéma du nouveau modèle](rapport/schema.png)

Version PDF : [`rapport/schema.pdf`](rapport/schema.pdf)

PK = clé primaire, FK = clé étrangère, U = unique. Les colonnes techniques `version`, `cree_le` et `modifie_le` sont cachées pour que ça reste lisible.

---

## Conclusion

Dans la partie I, la base existait et les classes Java devaient s'adapter à elle. Dans la partie II c'est l'inverse : j'ai écrit les classes et Hibernate a créé les tables.

Le plus important pour gérer plusieurs boutiques, c'est de bien séparer ce qui est commun (films, clients, employés) de ce qui dépend d'une boutique (prix, DVD, inscriptions, affectations).
