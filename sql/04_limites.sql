-- Question II-1 : requêtes qui montrent les limites du modèle existant.
-- Les insertions sont annulées à la fin (ROLLBACK), la base n'est pas modifiée.
SET NAMES utf8mb4;

-- 1. Locations enregistrées par un employé d'une autre boutique que celle du DVD
SELECT COUNT(*) AS locations, SUM(s.store_id <> i.store_id) AS employe_autre_boutique
FROM boutique.rental r
JOIN stock.inventory i ON i.inventory_id = r.inventory_id
JOIN boutique.staff s ON s.staff_id = r.staff_id;

-- 2. Mots de passe en SHA-1 sans sel : on retrouve directement "12345"
SELECT username, password = SHA1('12345') AS mot_de_passe_est_12345 FROM boutique.staff;

START TRANSACTION;

-- 3. Le même DVD loué à deux clients en même temps : MySQL accepte
INSERT INTO boutique.rental (rental_date, inventory_id, customer_id, staff_id)
VALUES (NOW(), 1, 1, 1), (NOW(), 1, 2, 1);
SELECT inventory_id, COUNT(*) AS locations_en_cours
FROM boutique.rental WHERE inventory_id = 1 AND return_date IS NULL GROUP BY inventory_id;

-- 4. Le même client créé dans une deuxième boutique : il faut dupliquer sa fiche
INSERT INTO client.customer (store_id, first_name, last_name, email, address_id, create_date)
SELECT 2, first_name, last_name, email, address_id, NOW() FROM client.customer WHERE customer_id = 1;
SELECT customer_id, store_id, email FROM client.customer WHERE email = 'MARY.SMITH@sakilacustomer.org';

-- 5. Trigger upd_film : une description ajoutée après coup n'arrive pas dans film_text
--    (NULL != 'texte' vaut NULL, donc le IF du trigger est faux)
INSERT INTO stock.film (title, language_id) VALUES ('SANS DESCRIPTION', 1);
UPDATE stock.film SET description = 'ajoutée après' WHERE title = 'SANS DESCRIPTION';
SELECT f.description AS dans_film, t.description AS dans_film_text
FROM stock.film f JOIN stock.film_text t ON t.film_id = f.film_id
WHERE f.title = 'SANS DESCRIPTION';

ROLLBACK;

-- 6. Fonction cassée : elle cherche stock.rental alors que la table est dans boutique
--    Erreur attendue : Table 'stock.rental' doesn't exist
SELECT stock.inventory_in_stock(1);
