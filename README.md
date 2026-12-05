# Project SOA – Car Rental Management

Spring Boot REST API for managing rental agencies, vehicles, clients, reservations, contracts, payments, and maintenance. Uses Java 17, Spring Boot, Spring Data JPA, MySQL, and Maven.

## Requirements

- JDK 17+
- MySQL on `localhost:3306`

## Configuration and run

Copy the safe configuration template and set database credentials through environment variables:

```bash
cp demo/src/main/resources/application.properties.example demo/src/main/resources/application.properties
export DB_USERNAME=your_mysql_user
export DB_PASSWORD=your_mysql_password
cd demo
./mvnw spring-boot:run
```

The application listens on port `8081` and uses the `/api` context path. The local
`application.properties` file is Git-ignored; do not commit database credentials.

## API examples

- Swagger UI: `http://localhost:8081/api/swagger-ui/index.html`
- List vehicles by category: `GET /api/vehicules/categorie/SUV`
- Filter vehicles by category and daily price: `GET /api/vehicules/categorie/SUV/tarif?min=50&max=150`
- Search vehicles by make: `GET /api/vehicules/recherche/marque/Toyota`
- Search by category and status: `GET /api/vehicules/recherche/categorie/SUV/statut/DISPONIBLE`
- Search by price range: `GET /api/vehicules/recherche/tarif/50/150`
- Search model text (case-insensitive): `GET /api/vehicules/recherche/modele/cor`
- Search category list: `GET /api/vehicules/recherche/categories/SUV,BERLINE`
- Check a registration: `GET /api/vehicules/recherche/immatriculation/120TU1001/existe`
- Count by status: `GET /api/vehicules/recherche/statut/DISPONIBLE/count`
- Three cheapest vehicles: `GET /api/vehicules/recherche/moins-chers`
- Search by agency ID: `GET /api/vehicules/recherche/agence/1`
- Vehicles without an agency: `GET /api/vehicules/recherche/sans-agence`
- Vehicles in an agency's city: `GET /api/vehicules/recherche/ville/Tunis`
- Vehicles with an equipment: `GET /api/vehicules/recherche/equipement/GPS`
- Vehicles with at least N equipment items: `GET /api/vehicules/recherche/equipements/minimum/2`
- Vehicles reserved by a client ID: `GET /api/vehicules/recherche/reserves-client/1`
- Vehicles never reserved: `GET /api/vehicules/recherche/jamais-reserves`
- Vehicles under maintenance on a date: `GET /api/vehicules/recherche/maintenance/2026-12-05`
- Vehicle counts by agency: `GET /api/vehicules/recherche/compter-par-agence`
- Vehicle detail (`/{id}`) fetches agency and equipment data together.
- List reservations by date: `GET /api/reservations/date?date=2026-12-05`
- List distinct vehicles reserved by client email: `GET /api/reservations/vehicules?email=client@example.com`

Vehicle categories: `CITADINE`, `BERLINE`, `SUV`, `UTILITAIRE`.

POST and PUT endpoints use validated request DTOs in `demo/src/main/java/com/example/demo/dto`.
Inputs are checked for required/non-blank values, valid email addresses, positive amounts and IDs,
non-negative prices, and valid date ranges.

## Project layout

```text
demo/src/main/java/com/example/demo/
├── controller/  HTTP endpoints
├── dto/         Validated request objects
├── entity/      JPA entities
├── enums/       Domain enumerations
├── repository/  Spring Data repositories
└── service/     Business logic
```
