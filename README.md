# Taskit REST API

Taskit is a production-grade Task Management REST API developed with Java, Spring Boot, Spring Data JPA, and PostgreSQL. The application is structured around a four-tier enterprise architecture (Controller, Service, Repository, Database), incorporating strict DTO-based input validation, transactional persistence, and automated unit testing.

---

## Architectural Overview

The application enforces a strict separation of concerns to maintain loose coupling and data integrity across the system:

```
[ Client / HTTP Request ]
           |
           v
  [ Controller Layer ]      TaskController (HTTP routing, status codes, @Valid checks)
           |
           v
   [ Service Layer ]        TaskService (Business logic, DTO mapping, status rules)
           |
           v
  [ Repository Layer ]      TaskRepository (Spring Data JPA abstraction)
           |
           v
   [ Database Layer ]       PostgreSQL (Persistent relational storage)
```

### Core Design Principles

- Data Transfer Objects (DTOs): Client requests are strictly bound to `CreateTaskRequest` rather than exposing internal database entities directly. This prevents mass-assignment vulnerabilities and protects database keys and timestamps.
- Defensive Input Validation: Fields are validated via Jakarta Bean Validation (`@NotBlank`, `@Size`, `@NotNull`) to reject blank titles or empty inputs before database interaction.
- Idiomatic HTTP Response Semantics: Endpoints return precise HTTP status codes: `201 Created` for new records, `200 OK` for reads and updates, `204 No Content` for deletions, and `404 Not Found` for nonexistent resources.

---

## Technology Stack

- Language: Java 21+
- Framework: Spring Boot
- Persistence & ORM: Spring Data JPA, Hibernate
- Database: PostgreSQL
- Input Validation: Jakarta Validation API (Hibernate Validator)
- Build & Dependency Management: Apache Maven
- Testing: JUnit 5

---

## Data Model

The primary domain entity is `Task`, mapped to the `tasks` table in PostgreSQL:

| Column Name | Data Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `id` | `BIGINT` | Primary Key, Generated Identity | Unique task identifier |
| `title` | `VARCHAR(300)` | Not Null, Length 3-100 | Descriptive title of the task |
| `description` | `TEXT` | Nullable | Detailed description of the task |
| `task_status` | `VARCHAR` | Not Null | Task lifecycle state (`TODO`, `IN_PROGRESS`, `DONE`) |
| `task_priority` | `VARCHAR` | Not Null | Task priority level (`LOW`, `MEDIUM`, `HIGH`) |
| `created_at` | `TIMESTAMP` | Not Null, Immutable | Automatic system creation timestamp |

---

## API Endpoints

### 1. Create Task
- Endpoint: `POST /tasks`
- Description: Creates a new task record. Initial status defaults to `TODO`.
- Request Headers: `Content-Type: application/json`
- Request Body:
```json
{
  "title": "Configure production database backup",
  "description": "Establish automated daily snapshots on PostgreSQL instance",
  "taskPriority": "HIGH"
}
```
- Success Response: `201 Created`
- Validation Error: `400 Bad Request`

### 2. Retrieve All Tasks
- Endpoint: `GET /tasks`
- Description: Returns a list of all stored tasks.
- Success Response: `200 OK`

![Postman GET All Tasks](docs/postman-get-all-tasks.png)

### 3. Retrieve Task by ID
- Endpoint: `GET /tasks/{id}`
- Description: Fetches details for a specific task.
- Success Response: `200 OK` (when found)
- Error Response: `404 Not Found` (when ID does not exist)

### 4. Update Task Status
- Endpoint: `PATCH /tasks/{id}/status?taskStatus={STATUS}`
- Description: Modifies the status of an existing task (`TODO`, `IN_PROGRESS`, `DONE`).
- Query Parameter: `taskStatus` (Required)
- Success Response: `200 OK` with updated task payload
- Error Response: `404 Not Found`

### 5. Delete Task
- Endpoint: `DELETE /tasks/{id}`
- Description: Removes a task from the database by ID.
- Success Response: `204 No Content`
- Error Response: `404 Not Found`

---

## Configuration and Setup

### Prerequisites
- Java Development Kit (JDK 21 or later)
- PostgreSQL installed and running locally
- Apache Maven

### Database Configuration
Ensure a PostgreSQL database named `taskmanager_db` exists:
```bash
createdb taskmanager_db
```

Verify your database connection properties in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/taskmanager_db
spring.datasource.username=YOUR_POSTGRES_USERNAME
spring.datasource.password=YOUR_POSTGRES_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Running the Application
```bash
./mvnw spring-boot:run
```
The server will start on port `8080`.

### Running Automated Tests
Execute the test suite using Maven:
```bash
./mvnw test
```

---

## Author

- Edwin Komagum
- GitHub: [github.com/edwin-ug](https://github.com/edwin-ug)
- LinkedIn: [linkedin.com/in/edwin-ug](https://www.linkedin.com/in/edwin-ug)
