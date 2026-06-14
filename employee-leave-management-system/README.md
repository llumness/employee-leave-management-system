# Employee Leave Management System

A Java Spring Boot REST API for managing employee leave requests, approvals, and rejections.

This project was designed as a portfolio application for backend developer roles. It reflects real business knowledge from HR, pension, and leave administration work while demonstrating Java backend development skills.

## Tech Stack

- Java 21
- Spring Boot 3
- Spring Web
- Spring Data JPA
- H2 in-memory database
- Maven
- Jakarta Validation
- Lombok

## Features

- Create employees
- View all employees
- View employee by ID
- Submit employee leave requests
- View all leave requests
- View pending leave requests
- View leave requests by employee
- Approve leave requests
- Reject leave requests
- Basic validation and exception handling

## Project Structure

```text
src/main/java/com/nicholas/leave
├── controller
├── dto
├── entity
├── exception
├── repository
└── service
```

## How to Run

### Requirements

- Java 21+
- Maven 3.9+

### Start the application

```bash
mvn spring-boot:run
```

The API will run at:

```text
http://localhost:8080
```

The H2 database console is available at:

```text
http://localhost:8080/h2-console
```

Use these values:

```text
JDBC URL: jdbc:h2:mem:leavedb
Username: sa
Password: leave blank
```

## API Endpoints

### Employees

#### Create employee

```http
POST /api/employees
```

Example request:

```json
{
  "firstName": "Nicholas",
  "lastName": "Allum",
  "email": "nicholas.allum@example.com",
  "department": "Human Resources",
  "jobTitle": "Business Operations Assistant"
}
```

#### Get all employees

```http
GET /api/employees
```

#### Get employee by ID

```http
GET /api/employees/{id}
```

### Leave Requests

#### Create leave request

```http
POST /api/leave-requests
```

Example request:

```json
{
  "employeeId": 1,
  "startDate": "2026-07-01",
  "endDate": "2026-07-05",
  "leaveType": "Vacation",
  "reason": "Annual vacation leave"
}
```

#### Get all leave requests

```http
GET /api/leave-requests
```

#### Get pending leave requests

```http
GET /api/leave-requests/pending
```

#### Get leave requests by employee

```http
GET /api/leave-requests/employee/{employeeId}
```

#### Approve leave request

```http
PATCH /api/leave-requests/{id}/approve
```

Example request:

```json
{
  "comment": "Approved based on available leave balance."
}
```

#### Reject leave request

```http
PATCH /api/leave-requests/{id}/reject
```

Example request:

```json
{
  "comment": "Rejected due to insufficient leave balance."
}
```

## Resume Bullet Points

- Built a Java Spring Boot REST API for employee leave management using layered architecture with controllers, services, repositories, DTOs, and entities.
- Implemented CRUD-style employee management and leave request workflows including pending, approved, and rejected statuses.
- Integrated Spring Data JPA with an H2 database and added validation/error handling for cleaner API responses.
- Designed the application around real HR leave administration processes, connecting business experience with backend software development.

## Future Improvements

- Add Spring Security and role-based access control
- Add leave balance calculations
- Add PostgreSQL support
- Add unit and integration tests
- Add Dockerfile and Docker Compose
- Add Swagger/OpenAPI documentation
