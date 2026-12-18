# Projet JEE / JPA : boutique de DVD

Mamadou Ismaila Fall, DIC2 GIT, École Polytechnique de Thiès

## Organisation

| Dossier | Contenu |
|---|---|
| `sql/` | Scripts de restauration (Partie I) |
| `TestJpa/` | Projet JPA standalone (Partie I, à venir) |
| `boutique-api/` | Projet Spring Boot (Partie II, à venir) |
| `rapport/` | Rapport et schéma exporté (à venir) |

## Démarrer la base et la restaurer

```
docker compose up -d
docker exec -it mysql-tp bash -c "mysql -u root -p < /sql/01_schema.sql"
docker exec -it mysql-tp bash -c "mysql -u root -p < /sql/02_data.sql"
```

Mot de passe de développement : `root`.
