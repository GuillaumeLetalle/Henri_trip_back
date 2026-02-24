# Henri Trip API

API REST minimale en Spring Boot 3 pour alimenter le front Angular Henri Trip. Les données de guides sont chargées en mémoire au démarrage (aucune base de données).

## Prérequis
- Java 21
- Maven 3.9+

## Lancer le projet
```
mvn spring-boot:run
```
Le serveur démarre sur le port `3000`.

## Endpoints
- `GET /api/guides` : renvoie les résumés (`GuideResumeDto`).
- `GET /api/guides/{id}` : renvoie le guide complet ou `404 {"message": "Guide non trouvé"}` si l'identifiant est absent.

## Notes
- Les données (Tokyo, Islande, Lisbonne) sont mockées en mémoire via `GuideService`.
- Le CORS autorise `http://localhost:4200` sur le préfixe `/api/**` pour intégrer le front Angular.
