# Employee & Department Management API

A RESTful backend application for managing employees and departments, built with **Java 25**, **Spring Boot 4.2.1**, and **PostgreSQL**.

The API provides CRUD operations for both resources, employee-to-department relationships, dynamic search and filtering, pagination, sorting, request validation, and centralized exception handling. Database schema changes are managed through **Flyway**, with Hibernate configured to validate the schema at startup.

## Features

### Department Management

- Create, retrieve, update, and delete departments.
- Automatically generate unique department codes from department names.
- Search departments by name using case-insensitive partial matching.
- Paginate and sort department listings.

### Employee Management

- Create, retrieve, update, and delete employees.
- Associate employees with existing departments.
- Retrieve department information alongside employee details.
- Search employees by name or email.
- Filter employees by department, employment type, status, and hire date.
- Paginate and sort employee listings.

### Validation & Error Handling

- Validate request payloads using Jakarta Bean Validation.
- Enforce case-insensitive uniqueness for department names and employee emails.
- Validate department references before assigning employees.
- Handle application and database exceptions centrally.
- Return consistent error responses with descriptive messages.

### Database & Persistence

- PostgreSQL relational database.
- Spring Data JPA with Hibernate.
- Flyway-managed SQL schema migrations.
- Hibernate schema validation using `ddl-auto: validate`.
- UUID-based primary keys and database constraints.

## Tech Stack

| Component             | Technology                  |
| --------------------- | --------------------------- |
| Language              | Java 25                     |
| Framework             | Spring Boot 4.2.1           |
| Web                   | Spring Web MVC              |
| Persistence           | Spring Data JPA / Hibernate |
| Database              | PostgreSQL                  |
| Database Migrations   | Flyway                      |
| Validation            | Jakarta Bean Validation     |
| Boilerplate Reduction | Lombok                      |
| Build Tool            | Maven                       |

## Project Structure

```text
.
├── docs/
│   └── sb_employee_department_management.postman_collection.json
├── src/
│   ├── main/
│   │   ├── java/com/doj0/employee_and_department_management/
│   │   │   ├── controller/       # REST controllers
│   │   │   ├── domain/
│   │   │   │   ├── enums/        # Employment types, statuses, sort fields
│   │   │   │   └── model/        # Department and Employee entities
│   │   │   ├── dto/              # Request, response, and error DTOs
│   │   │   ├── exception/        # Custom exceptions and global handler
│   │   │   ├── mapper/           # Entity-to-DTO mapping
│   │   │   ├── repository/       # Spring Data JPA repositories
│   │   │   ├── service/          # Business logic
│   │   │   └── specification/    # Dynamic query specifications
│   │   └── resources/
│   │       ├── application.yml
│   │       └── db/migration/     # Flyway SQL migrations
│   └── test/                     # Application tests
├── .env.example
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Getting Started

### Prerequisites

- Java 25
- PostgreSQL
- Git (to clone the repository)

A local Maven installation is not required because the project includes the Maven Wrapper.

### 1. Clone the repository

```bash
git clone <repository-url>
cd <project-directory>
```

### 2. Create the database

Create the development database in PostgreSQL:

```sql
CREATE DATABASE spring_employee_department_management_dev;
```

Flyway automatically applies the SQL migrations in `src/main/resources/db/migration` when the application starts.

### 3. Configure environment variables

Copy `.env.example` to `.env` and provide your PostgreSQL credentials:

```env
DB_USERNAME=your_db_username
DB_PASSWORD=your_db_password
```

The application loads this file through Spring's `spring.config.import` configuration. The `.env` file is excluded from Git.

### 4. Run the application

**Windows (PowerShell)**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS**

```bash
./mvnw spring-boot:run
```

Once started, the API is available at:

```text
http://localhost:8080
```

### 5. Build and run tests

Build the project:

```bash
./mvnw clean package
```

Run the test suite:

```bash
./mvnw test
```

PostgreSQL must be running and accessible using the configured datasource credentials.

## Configuration

The main application configuration is located at `src/main/resources/application.yml`.

| Setting             | Configuration                                                                |
| ------------------- | ---------------------------------------------------------------------------- |
| Datasource URL      | `jdbc:postgresql://localhost:5432/spring_employee_department_management_dev` |
| Datasource Username | `${DB_USERNAME}`                                                             |
| Datasource Password | `${DB_PASSWORD}`                                                             |
| Hibernate DDL Mode  | `validate`                                                                   |
| SQL Logging         | Enabled                                                                      |
| Root Log Level      | `INFO`                                                                       |

## Database Schema

The application uses two primary entities: `Department` and `Employee`.

### Department

| Column        | Type         | Description                            |
| ------------- | ------------ | -------------------------------------- |
| `id`          | UUID         | Primary key, generated by the database |
| `name`        | VARCHAR(150) | Required, unique department name       |
| `code`        | VARCHAR(255) | Required, unique department code       |
| `description` | TEXT         | Optional department description        |
| `location`    | TEXT         | Optional department location           |
| `created_at`  | TIMESTAMPTZ  | Creation timestamp                     |
| `updated_at`  | TIMESTAMPTZ  | Last update timestamp                  |

### Employee

| Column            | Type         | Description                               |
| ----------------- | ------------ | ----------------------------------------- |
| `id`              | UUID         | Primary key, generated by the database    |
| `department_id`   | UUID         | Foreign key referencing `departments(id)` |
| `first_name`      | VARCHAR(150) | Required first name                       |
| `last_name`       | VARCHAR(150) | Required last name                        |
| `email`           | VARCHAR(255) | Required, unique email address            |
| `phone_number`    | VARCHAR(11)  | Optional phone number                     |
| `job_title`       | VARCHAR(150) | Required job title                        |
| `employment_type` | VARCHAR(20)  | Employee employment type                  |
| `status`          | VARCHAR(20)  | Employee status                           |
| `hire_date`       | DATE         | Required hire date                        |
| `created_at`      | TIMESTAMPTZ  | Creation timestamp                        |
| `updated_at`      | TIMESTAMPTZ  | Last update timestamp                     |

**Relationship:** A department can have multiple employees, while each employee references a department through `department_id`. The foreign key uses `ON DELETE SET NULL`.

## API Reference

**Base URL:** `http://localhost:8080`

All endpoints consume and return JSON. Resource identifiers use UUIDs.

### Enums

**EmploymentType**

| Value       | Description               |
| ----------- | ------------------------- |
| `FULL_TIME` | Full-time employment      |
| `PART_TIME` | Part-time employment      |
| `CONTRACT`  | Contract-based employment |
| `INTERN`    | Internship                |

**EmployeeStatus**

| Value      | Description                 |
| ---------- | --------------------------- |
| `ACTIVE`   | Active employee             |
| `INACTIVE` | Inactive employee           |
| `ON_LEAVE` | Employee currently on leave |

The default employee status is `ACTIVE`.

### Department Endpoints

**Base path:** `/api/v1/departments`

| Method | Endpoint | Description                    | Success        |
| ------ | -------- | ------------------------------ | -------------- |
| GET    | `/`      | Retrieve paginated departments | 200 OK         |
| GET    | `/all`   | Retrieve all departments       | 200 OK         |
| GET    | `/{id}`  | Retrieve a department by ID    | 200 OK         |
| POST   | `/`      | Create a department            | 201 Created    |
| PUT    | `/{id}`  | Update a department            | 201 Created    |
| DELETE | `/{id}`  | Delete a department            | 204 No Content |

#### Search, Filtering & Sorting

`GET /api/v1/departments`

| Parameter   | Default      | Description                                       |
| ----------- | ------------ | ------------------------------------------------- |
| `keyword`   | —            | Case-insensitive partial match on department name |
| `page`      | `0`          | Zero-based page index                             |
| `size`      | `10`         | Number of records per page                        |
| `sortBy`    | `CREATED_AT` | Sort field: `CREATED_AT` or `NAME`                |
| `direction` | `DESC`       | Sort direction: `ASC` or `DESC`                   |

#### Create / Update Department

`POST /api/v1/departments`

`PUT /api/v1/departments/{id}`

**Request body:**

```json
{
  "name": "Engineering",
  "description": "Product engineering department",
  "location": "Manila, Philippines"
}
```

| Field         | Constraints                                           |
| ------------- | ----------------------------------------------------- |
| `name`        | Required, 2–150 characters, unique (case-insensitive) |
| `description` | Optional, maximum 500 characters                      |
| `location`    | Optional, maximum 1,000 characters                    |

**Department Code Generation**

Department codes are generated automatically using the first three alphanumeric characters of the department name, converted to uppercase.

If a generated code already exists, a three-digit numeric suffix is appended.

Examples:

| Department Name              | Generated Code |
| ---------------------------- | -------------- |
| Engineering                  | `ENG`          |
| Engineering (duplicate code) | `ENG001`       |

**Example response:**

```json
{
  "id": "8f14e45f-ceea-4f6f-b8b4-1c2f94b5f001",
  "name": "Engineering",
  "code": "ENG",
  "description": "Product engineering department",
  "location": "Manila, Philippines",
  "createdAt": "2026-01-15T08:00:00Z",
  "updatedAt": "2026-01-15T08:00:00Z"
}
```

#### Example Requests

```bash
# Create a department
curl -X POST http://localhost:8080/api/v1/departments \
  -H "Content-Type: application/json" \
  -d '{"name":"Engineering","description":"Product engineering","location":"Manila"}'

# Search and sort departments
curl "http://localhost:8080/api/v1/departments?keyword=eng&page=0&size=10&sortBy=NAME&direction=ASC"

# Update a department
curl -X PUT http://localhost:8080/api/v1/departments/{id} \
  -H "Content-Type: application/json" \
  -d '{"name":"Engineering","description":"Updated description","location":"Manila"}'

# Delete a department
curl -X DELETE http://localhost:8080/api/v1/departments/{id}
```

### Employee Endpoints

**Base path:** `/api/v1/employees`

| Method | Endpoint | Description                  | Success        |
| ------ | -------- | ---------------------------- | -------------- |
| GET    | `/`      | Retrieve paginated employees | 200 OK         |
| GET    | `/all`   | Retrieve all employees       | 200 OK         |
| GET    | `/{id}`  | Retrieve an employee by ID   | 200 OK         |
| POST   | `/`      | Create an employee           | 201 Created    |
| PUT    | `/{id}`  | Update an employee           | 201 Created    |
| DELETE | `/{id}`  | Delete an employee           | 204 No Content |

#### Search, Filtering & Sorting

`GET /api/v1/employees`

| Parameter            | Default      | Description                                                       |
| -------------------- | ------------ | ----------------------------------------------------------------- |
| `keyword`            | —            | Case-insensitive partial match on first name, last name, or email |
| `departmentId`       | —            | Filter by department UUID                                         |
| `employmentType`     | —            | Filter by employment type                                         |
| `status`             | —            | Filter by employee status                                         |
| `beforeHireDateFrom` | —            | Include employees hired on or after this date                     |
| `beforeHireDateTo`   | —            | Include employees hired on or before this date                    |
| `page`               | `0`          | Zero-based page index                                             |
| `size`               | `10`         | Number of records per page                                        |
| `sortBy`             | `CREATED_AT` | Sort field: `CREATED_AT`, `NAME`, or `HIRE_DATE`                  |
| `direction`          | `DESC`       | Sort direction: `ASC` or `DESC`                                   |

Date filters use the `YYYY-MM-DD` format.

#### Create / Update Employee

`POST /api/v1/employees`

`PUT /api/v1/employees/{id}`

**Request body:**

```json
{
  "departmentId": "8f14e45f-ceea-4f6f-b8b4-1c2f94b5f001",
  "firstName": "Jane",
  "lastName": "Doe",
  "email": "jane.doe@example.com",
  "phoneNumber": "09171234567",
  "jobTitle": "Software Engineer",
  "employmentType": "FULL_TIME",
  "status": "ACTIVE",
  "hireDate": "2026-01-15"
}
```

| Field            | Constraints                                             |
| ---------------- | ------------------------------------------------------- |
| `departmentId`   | Required; must reference an existing department         |
| `firstName`      | Required, 2–150 characters                              |
| `lastName`       | Required, 2–150 characters                              |
| `email`          | Required, valid email format, unique (case-insensitive) |
| `phoneNumber`    | Optional, 10–11 characters                              |
| `jobTitle`       | Required                                                |
| `employmentType` | Required; valid `EmploymentType` value                  |
| `status`         | Optional; defaults to `ACTIVE`                          |
| `hireDate`       | Required; today or earlier                              |

**Example response:**

```json
{
  "id": "b7d9d3e2-4a5b-4c8e-9f01-2b3c4d5e6f70",
  "department": {
    "id": "8f14e45f-ceea-4f6f-b8b4-1c2f94b5f001",
    "name": "Engineering",
    "code": "ENG",
    "description": "Product engineering department",
    "location": "Manila, Philippines"
  },
  "firstName": "Jane",
  "lastName": "Doe",
  "email": "jane.doe@example.com",
  "phoneNumber": "09171234567",
  "jobTitle": "Software Engineer",
  "employmentType": "FULL_TIME",
  "status": "ACTIVE",
  "hireDate": "2026-01-15",
  "createdAt": "2026-01-15T08:00:00Z",
  "updatedAt": "2026-01-15T08:00:00Z"
}
```

#### Example Requests

```bash
# Create an employee
curl -X POST http://localhost:8080/api/v1/employees \
  -H "Content-Type: application/json" \
  -d '{
    "departmentId": "8f14e45f-ceea-4f6f-b8b4-1c2f94b5f001",
    "firstName": "Jane",
    "lastName": "Doe",
    "email": "jane.doe@example.com",
    "phoneNumber": "09171234567",
    "jobTitle": "Software Engineer",
    "employmentType": "FULL_TIME",
    "status": "ACTIVE",
    "hireDate": "2026-01-15"
  }'

# Filter and sort employees
curl "http://localhost:8080/api/v1/employees?status=ACTIVE&employmentType=FULL_TIME&page=0&size=10&sortBy=NAME&direction=ASC"

# Update an employee
curl -X PUT http://localhost:8080/api/v1/employees/{id} \
  -H "Content-Type: application/json" \
  -d '{
    "departmentId": "8f14e45f-ceea-4f6f-b8b4-1c2f94b5f001",
    "firstName": "Jane",
    "lastName": "Doe",
    "email": "jane.doe@example.com",
    "phoneNumber": "09171234567",
    "jobTitle": "Senior Software Engineer",
    "employmentType": "FULL_TIME",
    "status": "ACTIVE",
    "hireDate": "2026-01-15"
  }'

# Delete an employee
curl -X DELETE http://localhost:8080/api/v1/employees/{id}
```

## Paginated Response

Paginated endpoints return Spring Data's standard `Page` response structure.

```json
{
  "content": [],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 10,
    "sort": {
      "sorted": true,
      "unsorted": false,
      "empty": false
    },
    "offset": 0,
    "paged": true,
    "unpaged": false
  },
  "totalElements": 0,
  "totalPages": 0,
  "last": true,
  "size": 10,
  "number": 0,
  "numberOfElements": 0,
  "first": true,
  "empty": true
}
```

## Error Handling

The application uses centralized exception handling to return consistent error responses.

**Example error response:**

```json
{
  "timestamp": "2026-01-15T08:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Department not found",
  "path": "/api/v1/departments/00000000-0000-0000-0000-000000000000"
}
```

### HTTP Status Codes

| Status            | Description                                                                      |
| ----------------- | -------------------------------------------------------------------------------- |
| `400 Bad Request` | Request validation failure, invalid enum value, or database constraint violation |
| `404 Not Found`   | Requested department or employee does not exist                                  |
| `409 Conflict`    | Duplicate department name or employee email                                      |
| `201 Created`     | Resource successfully created                                                    |
| `204 No Content`  | Resource successfully deleted                                                    |

Validation errors are returned as field-specific messages, joined in the response's `message` field using the `field: message` format.

## Postman Collection

A Postman collection containing the API requests is included in the repository:

```text
docs/sb_employee_department_management.postman_collection.json
```

Import the collection into Postman to test the endpoints. Update the UUIDs and request payloads to match the records in your local database.

---

## License

This project is intended for educational and portfolio purposes.
