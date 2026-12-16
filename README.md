# Employee Payroll App

A Spring Boot REST API application developed as part of the BridgeLabz Java Full Stack Development training program.

**Developer:** Rishika Dhanuka

## Project Overview

The Employee Payroll App provides REST APIs for managing employee payroll records using a layered architecture, dependency injection, DTOs, validation, exception handling and in-memory storage.

## Technologies Used

- Java 17
- Spring Boot 3.5.0
- Maven
- Spring Web
- Spring Data JPA
- MySQL
- Jakarta Bean Validation
- JUnit 5 and Mockito
- Git and GitHub
- CURL

## Use Cases

| Use Case | Description | Feature Branch |
|---|---|---|
| UC1 | Spring Boot project setup and dependencies | feature/UC1-ProjectSetup |
| UC2 | MySQL configuration and REST controller | feature/UC2-RestController |
| UC3 | DTO, data model and structured responses | feature/UC3-DTOModel |
| UC4 | Service layer and dependency injection | feature/UC4-ServiceLayer |
| UC5 | In-memory CRUD, validation and exception handling | feature/UC5-InMemoryStorage |

## Project Architecture

```text
com.bridgelabz.employeepayrollapp
├── EmployeePayrollAppApplication.java
├── controllers
│   └── EmployeePayrollController.java
├── dto
│   ├── EmployeePayrollDTO.java
│   └── ResponseDTO.java
├── exceptions
│   ├── EmployeePayrollNotFoundException.java
│   └── GlobalExceptionHandler.java
├── model
│   └── EmployeePayrollData.java
└── services
    ├── IEmployeePayrollService.java
    └── EmployeePayrollService.java
```

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /employeepayrollservice/get | Retrieve all employees |
| GET | /employeepayrollservice/get/{empId} | Retrieve employee by ID |
| POST | /employeepayrollservice/create | Create employee |
| PUT | /employeepayrollservice/update/{empId} | Update employee |
| DELETE | /employeepayrollservice/delete/{empId} | Delete employee |

## Running the Application

Clone the repository and switch to the development branch.

```bash
git clone https://github.com/dhanukarishika/EmployeePayrollApp.git
cd EmployeePayrollApp
git switch develop
```

Create the MySQL database.

```sql
CREATE DATABASE IF NOT EXISTS payroll_service;
```

Configure database credentials using environment variables.

```bash
export DB_USERNAME=root
read -s "DB_PASSWORD?Enter MySQL password: "
export DB_PASSWORD
echo
```

Run the application.

```bash
mvn clean test
mvn spring-boot:run
```

The application runs on port 8080.

## Sample API Request

```bash
curl -X POST \
-H "Content-Type: application/json" \
-d '{"name":"Rishika","salary":50000}' \
http://localhost:8080/employeepayrollservice/create
```

## Testing

The application includes automated tests covering the application context, REST controller, service layer, data model and response DTO.

```bash
mvn clean test
```

## Storage

Employee records are currently maintained in an in-memory ArrayList. MySQL connectivity is configured, but employee records are not persisted to database tables in these use cases.

## Branching Strategy

- main: Project documentation.
- develop: Complete integrated implementation.
- feature branches: Individual use case implementations.

## Commit Convention

```text
[Rishika Dhanuka]: Description of implementation
```

## Author

Rishika Dhanuka

BridgeLabz — Java Full Stack Development
