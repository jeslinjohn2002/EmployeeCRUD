# Employee Management System

## Project Overview

A RESTful Employee Management System developed using Java and Spring Boot. The application provides APIs to create, retrieve, update, and deactivate employee records. It uses MySQL for persistent data storage and includes input validation and exception handling.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Jakarta Bean Validation
- Postman

## Features

- Create employee records
- Retrieve all employees
- Retrieve an employee by ID
- Update employee details
- Soft-delete employees by changing their status to `INACTIVE`
- Validate employee input
- Prevent duplicate email addresses
- Handle missing employees and invalid requests
- Return appropriate HTTP status codes

## Prerequisites

- Java 17 or a compatible configured JDK
- MySQL Server
- Spring Tool Suite (STS) or another Java IDE
- Postman

## Database Configuration

Create the database in MySQL:

```sql
CREATE DATABASE employee_db;
```

Configure the database connection in `src/main/resources/application.properties`.

Set your MySQL username and password locally. Do not commit database passwords or other secrets to GitHub.

## Run the Application

1. Open the project in Spring Tool Suite.
2. Configure the MySQL database connection.
3. Update Maven dependencies.
4. Run `EmployeeCrudApplication.java` as a Spring Boot application.
5. Send API requests to `http://localhost:8080`.

## API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employees` | Create an employee |
| GET | `/api/employees` | Retrieve employees |
| GET | `/api/employees/{id}` | Retrieve an employee by ID |
| PUT | `/api/employees/{id}` | Update an employee |
| DELETE | `/api/employees/{id}` | Deactivate an employee |

## Validation and Exception Handling

The application validates employee fields and handles errors such as invalid input, duplicate email addresses, and employee IDs that do not exist.

Expected HTTP status codes include:

- `200 OK` — successful request
- `201 Created` — resource created
- `204 No Content` — successful deletion or deactivation
- `400 Bad Request` — invalid input
- `404 Not Found` — employee not found
- `409 Conflict` — duplicate email or conflicting data
- `500 Internal Server Error` — unexpected server error

## Testing

The REST API has been tested using Postman for CRUD operations, input validation, duplicate-email handling, nonexistent employee handling, and soft-delete behavior.

The Postman collection should be included in the repository for repeatable testing.

## Author

Developed as a Java Spring Boot Employee Management System project.
