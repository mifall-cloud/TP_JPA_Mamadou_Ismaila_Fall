# Projet JEE / JPA : boutique de DVD

**Mamadou Ismaila Fall**, DIC2 GIT, École Polytechnique de Thiès

## 📄 [Lire le rapport](RAPPORT.md)

| Dossier | Contenu |
|---|---|
| [`RAPPORT.md`](RAPPORT.md) | Réponses à toutes les questions |
| [`sql/`](sql) | Restauration, nouveau film, tests des limites, nouveau schéma |
| [`TestJpa/`](TestJpa) | Partie I : entités JPA et `ListActeur` |
| [`boutique-api/`](boutique-api) | Partie II : projet Spring Boot |
| [`rapport/`](rapport) | Schéma en PNG et PDF |

## Lancer le projet

Il faut Docker et Java 21. Maven n'est pas nécessaire, `mvnw` le télécharge.

```
# 1. Démarrer MySQL et restaurer la base (mot de passe : root)
docker compose up -d
docker exec -it mysql-tp bash -c "mysql -u root -p < /sql/01_schema.sql"
docker exec -it mysql-tp bash -c "mysql -u root -p < /sql/02_data.sql"
docker exec -it mysql-tp bash -c "mysql -u root -p < /sql/03_nouveau_film.sql"

# 2. Partie I : liste des acteurs
cd TestJpa
.\mvnw compile exec:java

# 3. Partie II : génération des schémas, puis tests
cd ..\boutique-api
.\mvnw spring-boot:run
.\mvnw test
```
