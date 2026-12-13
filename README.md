# MedCore · Backend API

MedCore brings patient registration, doctor records, charge setup and billing into one hospital management application.

[Companion frontend](https://github.com/monis115/MedCoreFrontend) · [Dependencies](pom.xml)

## Local Docker sandbox

Run from the repository root with Docker Compose v2. This is a disposable development configuration. Use fictional records only.

```sh
docker compose -f compose.local.yaml up --build
```

The API listens on http://localhost:8081. Start the companion frontend separately. H2 runs in memory and resets when the API stops.

[View the entity map and field diagrams](docs/database.md)

Stop with `docker compose -f compose.local.yaml down -v` to discard sandbox data.

## How the application fits together

```mermaid
flowchart TD
  UI["Angular 21 in a browser or Electron"] -->|HTTP| API["Spring Boot 3.2.2 on Java 17"]
  API --> S["Patient and billing services"]
  S --> J["Spring Data JPA"]
  J --> DB[("H2")]
```

## Run locally

Use JDK 17 and Maven 3.9. Review the [configuration](src/main/resources/application.properties) before startup. Use a disposable database and synthetic records only.

```sh
export SPRING_DATASOURCE_URL='jdbc:h2:mem:medcore_demo;DB_CLOSE_DELAY=-1'
export SPRING_JPA_HIBERNATE_DDL_AUTO=create-drop
mvn spring-boot:run
```

The in-memory database resets when the process exits. The configured HTTP port is 8081.

## Patient API

[Controller source](src/main/java/com/medcore/backend/controller/PatientController.java) · [Postman collection](docs/local.postman_collection.json)

| Method | Path | Purpose |
| --- | --- | --- |
| GET | `/api/patients` | List patients |\n| GET | `/api/patients/{id}` | Retrieve one record |\n| POST | `/api/patients/add` | Register a patient |\n| PUT | `/api/patients/update/{id}` | Update a patient |\n| DELETE | `/api/patients/delete/{id}` | Remove a patient |

## Selected entity relationship

```mermaid
erDiagram
    BILL ||--o{ BILL_ITEM : contains
```

The bill owns its line items with cascading operations and orphan removal. See [Bill](src/main/java/com/medcore/backend/entity/Bill.java).

Import the collection and verify the local base URL before sending requests. The examples use GET only. Run `mvn test` with the same isolated configuration.
