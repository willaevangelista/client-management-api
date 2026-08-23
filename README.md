<div align='center' id='top'>

# Client CRUD - Spring Boot REST API

  ![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
  ![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
  ![Hibernate](https://img.shields.io/badge/hibernate-%2359666C.svg?style=for-the-badge&logo=hibernate&logoColor=white)
  ![H2](https://img.shields.io/badge/h2database-%23336791.svg?style=for-the-badge&logo=h2&logoColor=white)
  ![Maven](https://img.shields.io/badge/maven-%23C71A36.svg?style=for-the-badge&logo=apachemaven&logoColor=white)

</div>

A Spring Boot application built to practice **REST API development, ORM, and Bean Validation** concepts. The project implements a complete CRUD (Create, Read, Update, Delete) for a `Client` resource, including paginated search, custom exception handling, and field-level validation.
<br><br>
The goal of this project is to expose a REST web service for managing clients, where each client has a name, CPF (Brazilian individual registry number), income, birth date, and number of children. The API must support paginated listing, retrieval by id, insertion, update, and deletion of clients, while properly handling not-found and validation errors.

---

## Table of Contents
- [Technologies](#technologies)
- [Architecture](#architecture)
- [Project Structure](#projectStructure)
- [Domain Model](#domainModel)
- [Endpoints](#endpoints)
- [Exception Handling](#exceptionHandling)
- [Validation Rules](#validationRules)
- [Seeding Data](#seedingData)
- [Running Locally](#runningLocally)
- [Running Tests](#runningTests)
- [License](#license)

---

<div id='technologies'/>

## Technologies

| Badge | Technology | Purpose |
|---|---|---|
| ![Java](https://img.shields.io/badge/Java_21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white) | Java | Programming language |
| ![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white) | Spring Boot | Application framework |
| ![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white) | Hibernate / JPA | Object-Relational Mapping (ORM) |
| ![H2](https://img.shields.io/badge/H2_Database-336791?style=for-the-badge&logo=h2&logoColor=white) | H2 Database | In-memory relational database (test/dev environment) |
| ![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white) | Maven | Build and dependency management |

---

<div id='architecture'/>

## Architecture

This project follows a classic **layered architecture**, separating responsibilities across controllers, services, DTOs, and exception handling:

- **controllers**: expose the REST endpoints and delegate business logic to the service layer.
- **services**: contain the business logic, orchestrate repository calls, and throw domain-specific exceptions when needed.
- **entities**: contain the JPA entity (`Client`), mapped through standard Hibernate annotations.
- **dtos**: Data Transfer Objects used to decouple the REST API contract from the persistence model, including Bean Validation constraints.
- **repositories**: Spring Data JPA repositories responsible for database access.
- **exceptions**: custom exceptions (`ResourceNotFoundException`, `DatabaseException`) and supporting error-response classes (`CustomError`, `ValidationError`, `FieldMessage`).
- **resources**: application configuration files (`application.properties`, `application-test.properties`) and the seed data script (`import.sql`).

---

<div id='projectStructure'/>

## Project Structure

```
client-crud/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/willaevangelista/clientmanagement/
│   │   │       ├── controllers/
│   │   │       │   └── ClientController.java
│   │   │       ├── dto/
│   │   │       │   └── ClientDTO.java
│   │   │       ├── entities/
│   │   │       │   └── Client.java
│   │   │       ├── exceptions/
│   │   │       │   ├── ControllerExceptionHandler.java
│   │   │       │   ├── CustomError.java
│   │   │       │   ├── DatabaseException.java
│   │   │       │   ├── FieldMessage.java
│   │   │       │   ├── ResourceNotFoundException.java
│   │   │       │   └── ValidationError.java
│   │   │       ├── repositories/
│   │   │       │   └── ClientRepository.java
│   │   │       ├── services/
│   │   │       │   └── ClientService.java
│   │   │       └── ClientManagementApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-test.properties
│   │       └── import.sql
│   └── test/
│       └── java/
│           └── com/willaevangelista/clientmanagement/
│               └── ... (unit and integration tests)
├── .gitignore
├── LICENSE
└── README.md
```

---

<div id='domainModel'/>

## Domain Model

The `Client` entity represents a client of the system and contains the following attributes:

| Attribute | Type | Description |
|---|---|---|
| `id` | `Long` | Unique identifier |
| `name` | `String` | Client's full name |
| `cpf` | `String` | Client's CPF (Brazilian tax ID) |
| `income` | `Double` | Client's income |
| `birthDate` | `Instant` | Client's date of birth |
| `children` | `Integer` | Number of children |

> Note: due to JPA's default naming strategy, camelCase attributes are persisted in snake_case. For example, the `birthDate` attribute is stored as the `birth_date` column in the database, and the seed script follows this same convention.

---

<div id='endpoints'/>

## Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/clients` | Paginated search of clients |
| `GET` | `/clients/{id}` | Find a client by id |
| `POST` | `/clients` | Insert a new client |
| `PUT` | `/clients/{id}` | Update an existing client |
| `DELETE` | `/clients/{id}` | Delete a client |

---

<div id='exceptionHandling'/>

## Exception Handling

The application handles the following scenarios through a global exception handler (`ControllerExceptionHandler`):

| Scenario | HTTP Status | Exception |
|---|---|---|
| Id not found (`GET` by id, `PUT`, `DELETE`) | `404 Not Found` | `ResourceNotFoundException` |
| Database integrity violation | `400 Bad Request` | `DatabaseException` |
| Bean Validation failure | `422 Unprocessable Entity` | `MethodArgumentNotValidException` (mapped to `ValidationError`) |

Validation errors return a custom response body containing a list of field-specific error messages, making it clear which field failed validation and why.

---

<div id='validationRules'/>

## Validation Rules

The following validation rules are applied to `ClientDTO`:

- **name**: must not be empty (`@NotBlank`).
- **birthDate**: must not be a future date (`@PastOrPresent`).

When a validation rule is violated, the API responds with status `422` and a custom error message for each invalid field.

---

<div id='seedingData'/>

## Seeding Data

On startup, the application populates the H2 in-memory database with **10 clients containing meaningful, realistic data** via `import.sql`, allowing the API endpoints to be tested immediately without any manual data entry.

---

<div id='runningLocally'/>

## Running Locally

```bash
./mvnw spring-boot:run
```

Once the application starts, the H2 console will be available at:

```
http://localhost:8080/h2-console
```

Use the JDBC URL configured in `application.properties` to connect and explore the seeded data.

The REST API will be available at:

```
http://localhost:8080/clients
```

---

<div id='runningTests'/>

## Running Tests

The project has a dedicated test environment configured in `application-test.properties`, using the H2 database. To run the test suite:

```bash
./mvnw test
```

---

<div id='license'/>

## License

This project is licensed under the MIT License - see the `LICENSE` file for details.

<div align='right'>

  [Back to top of page ⬆️](#top)

</div>
