-- Question I-2 : ajout d'un film dans stock.film
SET NAMES utf8mb4;

INSERT INTO stock.film (title, description, release_year, language_id, rental_duration,
                        rental_rate, length, replacement_cost, rating, special_features)
VALUES ('LA NOIRE DE...', 'Un film d''Ousmane Sembène sur une jeune Sénégalaise partie travailler à Antibes',
        1966, (SELECT language_id FROM stock.language WHERE name = 'French'),
        5, 2.99, 65, 14.99, 'PG', 'Trailers,Commentaries');

-- Vérification : le film doit être dans les 3
SELECT film_id, title, release_year, rental_rate FROM stock.film      WHERE title = 'LA NOIRE DE...';
SELECT film_id, title, description               FROM stock.film_text WHERE title = 'LA NOIRE DE...';
SELECT FID, title, category, price, actors       FROM stock.film_list WHERE title = 'LA NOIRE DE...';
