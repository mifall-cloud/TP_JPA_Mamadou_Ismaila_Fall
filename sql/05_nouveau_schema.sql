
/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `dvd_reseau` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `dvd_reseau`;
DROP TABLE IF EXISTS `affectation`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `affectation` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `date_debut` date NOT NULL,
  `date_fin` date DEFAULT NULL,
  `role` varchar(20) NOT NULL,
  `boutique_id` bigint NOT NULL,
  `employe_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_affectation` (`employe_id`,`boutique_id`,`date_debut`),
  KEY `FKqfuxrbvkb2ulvjyce9a4nf8ms` (`boutique_id`),
  CONSTRAINT `FKogrmeokghiov4cl2eya6riy4e` FOREIGN KEY (`employe_id`) REFERENCES `employe` (`id`),
  CONSTRAINT `FKqfuxrbvkb2ulvjyce9a4nf8ms` FOREIGN KEY (`boutique_id`) REFERENCES `boutique` (`id`),
  CONSTRAINT `affectation_chk_1` CHECK ((`role` in (_utf8mb4'GERANT',_utf8mb4'VENDEUR')))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `boutique`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `boutique` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `active` bit(1) NOT NULL,
  `code_postal` varchar(15) DEFAULT NULL,
  `quartier` varchar(80) DEFAULT NULL,
  `rue` varchar(120) DEFAULT NULL,
  `code` varchar(20) NOT NULL,
  `devise` varchar(3) NOT NULL,
  `nom` varchar(100) NOT NULL,
  `telephone` varchar(25) DEFAULT NULL,
  `ville_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK6jqhb1tc85wdogv1c2uvglmhp` (`code`),
  KEY `FKbr0uq9am2w4uini8v2tpyx1w9` (`ville_id`),
  CONSTRAINT `FKbr0uq9am2w4uini8v2tpyx1w9` FOREIGN KEY (`ville_id`) REFERENCES `ville` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `employe`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employe` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `actif` bit(1) NOT NULL,
  `email` varchar(150) NOT NULL,
  `mot_de_passe_hash` varchar(100) NOT NULL,
  `nom` varchar(60) NOT NULL,
  `prenom` varchar(60) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK13xeyi3ex32ti4t6i4sotp28i` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `pays`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pays` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `code` varchar(2) NOT NULL,
  `nom` varchar(80) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKiievwshu2sv589awso3xwlb5f` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `ville`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ville` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `nom` varchar(80) NOT NULL,
  `pays_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK5ak72iyy65hfya4frs9pkprin` (`pays_id`),
  CONSTRAINT `FK5ak72iyy65hfya4frs9pkprin` FOREIGN KEY (`pays_id`) REFERENCES `pays` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `dvd_client` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `dvd_client`;
DROP TABLE IF EXISTS `client`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `client` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `actif` bit(1) NOT NULL,
  `code_postal` varchar(15) DEFAULT NULL,
  `quartier` varchar(80) DEFAULT NULL,
  `rue` varchar(120) DEFAULT NULL,
  `email` varchar(150) DEFAULT NULL,
  `nom` varchar(60) NOT NULL,
  `prenom` varchar(60) NOT NULL,
  `telephone` varchar(25) DEFAULT NULL,
  `ville_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKbfgjs3fem0hmjhvih80158x29` (`email`),
  KEY `FKacdpdqoo2kra7incvinascg7` (`ville_id`),
  CONSTRAINT `FKacdpdqoo2kra7incvinascg7` FOREIGN KEY (`ville_id`) REFERENCES `dvd_reseau`.`ville` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `inscription`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `inscription` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `date_inscription` date NOT NULL,
  `numero_carte` varchar(30) NOT NULL,
  `boutique_id` bigint NOT NULL,
  `client_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_inscription` (`client_id`,`boutique_id`),
  UNIQUE KEY `UK95tbbsw640esjdgnn5kykjd3a` (`numero_carte`),
  KEY `FKhbnoyn48qm1s8iqfk051413j1` (`boutique_id`),
  CONSTRAINT `FKc5c71nlgdllxtfc0i3ya5kav2` FOREIGN KEY (`client_id`) REFERENCES `client` (`id`),
  CONSTRAINT `FKhbnoyn48qm1s8iqfk051413j1` FOREIGN KEY (`boutique_id`) REFERENCES `dvd_reseau`.`boutique` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `dvd_catalogue` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `dvd_catalogue`;
DROP TABLE IF EXISTS `acteur`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `acteur` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `nom` varchar(60) NOT NULL,
  `prenom` varchar(60) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `categorie`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `categorie` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `nom` varchar(50) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK89y3d23ia9ruhfhdmya9aspq7` (`nom`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `exemplaire`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `exemplaire` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `code_barres` varchar(50) NOT NULL,
  `statut` varchar(20) NOT NULL,
  `boutique_id` bigint NOT NULL,
  `film_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKimmpoi6awxg6u47994py5hqwu` (`code_barres`),
  KEY `idx_exemplaire_boutique_statut` (`boutique_id`,`statut`),
  KEY `FKdy1q6dt1fkgqe2k3l4wot8uhb` (`film_id`),
  CONSTRAINT `FKbkhtfa8u3ypo043llklefnptl` FOREIGN KEY (`boutique_id`) REFERENCES `dvd_reseau`.`boutique` (`id`),
  CONSTRAINT `FKdy1q6dt1fkgqe2k3l4wot8uhb` FOREIGN KEY (`film_id`) REFERENCES `film` (`id`),
  CONSTRAINT `exemplaire_chk_1` CHECK ((`statut` in (_utf8mb4'DISPONIBLE',_utf8mb4'LOUE',_utf8mb4'VENDU',_utf8mb4'HORS_SERVICE')))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `film`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `film` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `annee_sortie` int DEFAULT NULL,
  `classification` varchar(20) NOT NULL,
  `description` varchar(4000) DEFAULT NULL,
  `duree` int DEFAULT NULL,
  `titre` varchar(200) NOT NULL,
  `langue_id` bigint NOT NULL,
  `langue_originale_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKo29bdlo4v9m1eb5lby94c689r` (`langue_id`),
  KEY `FKhnahaonl1lsuug19bl6m6j6xm` (`langue_originale_id`),
  CONSTRAINT `FKhnahaonl1lsuug19bl6m6j6xm` FOREIGN KEY (`langue_originale_id`) REFERENCES `langue` (`id`),
  CONSTRAINT `FKo29bdlo4v9m1eb5lby94c689r` FOREIGN KEY (`langue_id`) REFERENCES `langue` (`id`),
  CONSTRAINT `film_chk_1` CHECK ((`classification` in (_utf8mb4'TOUS_PUBLICS',_utf8mb4'MOINS_12',_utf8mb4'MOINS_16',_utf8mb4'MOINS_18')))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `film_acteur`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `film_acteur` (
  `film_id` bigint NOT NULL,
  `acteur_id` bigint NOT NULL,
  PRIMARY KEY (`film_id`,`acteur_id`),
  KEY `FKjh5mfawynid8ha8nxr1025yt0` (`acteur_id`),
  CONSTRAINT `FKaw599el44o5vetympyw5pmd49` FOREIGN KEY (`film_id`) REFERENCES `film` (`id`),
  CONSTRAINT `FKjh5mfawynid8ha8nxr1025yt0` FOREIGN KEY (`acteur_id`) REFERENCES `acteur` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `film_bonus`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `film_bonus` (
  `film_id` bigint NOT NULL,
  `bonus` varchar(30) NOT NULL,
  PRIMARY KEY (`film_id`,`bonus`),
  CONSTRAINT `FKh9vqeapebt97x80msnud6gj9q` FOREIGN KEY (`film_id`) REFERENCES `film` (`id`),
  CONSTRAINT `film_bonus_chk_1` CHECK ((`bonus` in (_utf8mb4'BANDE_ANNONCE',_utf8mb4'COMMENTAIRES',_utf8mb4'SCENES_COUPEES',_utf8mb4'COULISSES')))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `film_categorie`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `film_categorie` (
  `film_id` bigint NOT NULL,
  `categorie_id` bigint NOT NULL,
  PRIMARY KEY (`film_id`,`categorie_id`),
  KEY `FKhlwrf0rcwejn5uxs343ooedyd` (`categorie_id`),
  CONSTRAINT `FKbry19jyum4dgibm90ea0udeb4` FOREIGN KEY (`film_id`) REFERENCES `film` (`id`),
  CONSTRAINT `FKhlwrf0rcwejn5uxs343ooedyd` FOREIGN KEY (`categorie_id`) REFERENCES `categorie` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `langue`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `langue` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `nom` varchar(50) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK39hkpk548907voffs0cxdt8d3` (`nom`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `tarif`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tarif` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `duree_location_jours` int NOT NULL,
  `prix_location` decimal(10,2) NOT NULL,
  `prix_vente` decimal(10,2) DEFAULT NULL,
  `boutique_id` bigint NOT NULL,
  `film_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_tarif_film_boutique` (`film_id`,`boutique_id`),
  KEY `FKpjuatb3bcrlg1qqbl2osniex8` (`boutique_id`),
  CONSTRAINT `FKpjuatb3bcrlg1qqbl2osniex8` FOREIGN KEY (`boutique_id`) REFERENCES `dvd_reseau`.`boutique` (`id`),
  CONSTRAINT `FKqrxaij4qwol4fgovavrmlof97` FOREIGN KEY (`film_id`) REFERENCES `film` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `dvd_operation` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `dvd_operation`;
DROP TABLE IF EXISTS `ligne_vente`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ligne_vente` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `prix` decimal(10,2) NOT NULL,
  `exemplaire_id` bigint NOT NULL,
  `vente_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKf9xj85nr8y5pjtf06nybye6wc` (`exemplaire_id`),
  KEY `FK4iy27c4rb0utgahe1bws10bj4` (`vente_id`),
  CONSTRAINT `FK4iy27c4rb0utgahe1bws10bj4` FOREIGN KEY (`vente_id`) REFERENCES `vente` (`id`),
  CONSTRAINT `FKe1g877w1q3so027jqej8pd2j1` FOREIGN KEY (`exemplaire_id`) REFERENCES `dvd_catalogue`.`exemplaire` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `location`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `location` (
  `date_debut` date NOT NULL,
  `date_retour` date DEFAULT NULL,
  `date_retour_prevue` date NOT NULL,
  `id` bigint NOT NULL,
  `exemplaire_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK9swoojjlkfm29buf8emghpc8e` (`exemplaire_id`),
  CONSTRAINT `FK9swoojjlkfm29buf8emghpc8e` FOREIGN KEY (`exemplaire_id`) REFERENCES `dvd_catalogue`.`exemplaire` (`id`),
  CONSTRAINT `FKgpeq7b0q3309wihoor1hups47` FOREIGN KEY (`id`) REFERENCES `operation` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `operation`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `operation` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `date_operation` datetime(6) NOT NULL,
  `montant` decimal(12,2) NOT NULL,
  `boutique_id` bigint NOT NULL,
  `client_id` bigint DEFAULT NULL,
  `employe_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_operation_boutique_date` (`boutique_id`,`date_operation`),
  KEY `FKiwcyjtcuc5n54j4tadowmkxdn` (`client_id`),
  KEY `FK5ys7afhy0siewc0o3is4wt31w` (`employe_id`),
  CONSTRAINT `FK5ys7afhy0siewc0o3is4wt31w` FOREIGN KEY (`employe_id`) REFERENCES `dvd_reseau`.`employe` (`id`),
  CONSTRAINT `FKiwcyjtcuc5n54j4tadowmkxdn` FOREIGN KEY (`client_id`) REFERENCES `dvd_client`.`client` (`id`),
  CONSTRAINT `FKn7lf0b09u812mtj4rlg57unmf` FOREIGN KEY (`boutique_id`) REFERENCES `dvd_reseau`.`boutique` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `paiement`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `paiement` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cree_le` datetime(6) NOT NULL,
  `modifie_le` datetime(6) NOT NULL,
  `version` bigint NOT NULL,
  `date_paiement` datetime(6) NOT NULL,
  `mode` varchar(20) NOT NULL,
  `montant` decimal(12,2) NOT NULL,
  `operation_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FKji8rnihsuew1tthikbd4flfne` (`operation_id`),
  CONSTRAINT `FKji8rnihsuew1tthikbd4flfne` FOREIGN KEY (`operation_id`) REFERENCES `operation` (`id`),
  CONSTRAINT `paiement_chk_1` CHECK ((`mode` in (_utf8mb4'ESPECES',_utf8mb4'CARTE',_utf8mb4'MOBILE_MONEY')))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
DROP TABLE IF EXISTS `vente`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `vente` (
  `id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  CONSTRAINT `FKkxqkginlawfriwn7vov12i0cc` FOREIGN KEY (`id`) REFERENCES `operation` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

