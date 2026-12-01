# Gestion de bibliothèque — Microservices

Application de gestion des étudiants, des livres et des emprunts, construite en **architecture microservices** avec Spring Boot et Spring Cloud.

## Architecture

```
Client
  │
API Gateway  :9090
  ├── /api1/**  →  StudentManagement   (étudiants)
  ├── /api2/**  →  Bookmanagment       (livres)
  └── /api3/**  →  EmpruntMangement    (emprunts)

Service Registry (Eureka) :8761  ← tous les services s'y enregistrent

EmpruntMangement ──Kafka (topic « student-topic »)──▶ StudentManagement
```

Chaque service dispose de **sa propre base PostgreSQL**. Les services sont découverts dynamiquement via Eureka, et la gateway route les requêtes vers eux.

## Services

| Service | Rôle | Endpoints principaux |
|---|---|---|
| `ServiceRegistry` | Annuaire des services (Eureka) | — |
| `api_gateway` | Point d'entrée unique, routage | — |
| `StudentManagement` | Gestion des étudiants | `GET /api1/students`, `/{id}`, `/etudiantsByLastName`, `/ByVille` ; `PUT`, `DELETE` |
| `Bookmanagment` | Gestion des livres | `GET /api2/books`, `/{code}` ; `PUT`, `DELETE` |
| `EmpruntMangement` | Emprunts et retours | `POST /api3/emprunter`, `POST /api3/retourner`, `GET /api3/etudiant/{code}` |

Quand un emprunt est enregistré, `EmpruntMangement` publie un événement sur Kafka (`student-topic`) que `StudentManagement` consomme.

## Technologies

Java 17, Spring Boot 4, Spring Data JPA, Spring Cloud (Eureka, Gateway), Apache Kafka, PostgreSQL, Maven.

## Lancer le projet

Prérequis : Java 17, Maven, PostgreSQL, Kafka (sur `localhost:9092`).

1. **Bases de données** : crée les bases `dbBookmanagment`, `dbEmpruntMangement` et `dbStudentManagment`, puis renseigne ton utilisateur et ton mot de passe dans le `application.properties` de chaque service. Les tables sont créées automatiquement.
2. **Démarre Kafka** en local.
3. **Lance les services dans cet ordre**, chacun dans son dossier avec `./mvnw spring-boot:run` (ou depuis IntelliJ) :
   1. `ServiceRegistry` (le tableau de bord Eureka s'ouvre sur http://localhost:8761)
   2. `StudentManagement`, `Bookmanagment`, `EmpruntMangement`
   3. `api_gateway`
4. **Teste** via la gateway, par exemple : `GET http://localhost:9090/api2/books`.

## Auteure

**Eya Benali**
