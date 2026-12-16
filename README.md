# EmployeePayrollApp

A beginner-friendly **Spring Boot REST API** for managing employee records, built for the BridgeLabz assignment.
Records are kept **in memory using an `ArrayList`** (no database yet), so all data is lost when the application stops.

## Technologies

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot 3.5.0 | Framework (Spring Web + Validation) |
| Maven | Build tool |
| JUnit 5 | Unit tests |
| Mockito | Fake (mock) objects in controller tests |

## Use cases covered

| Section | Use case | What was built | Git branch |
|---|---|---|---|
| 1 | UC1 | Project setup: `pom.xml`, dependencies, `application.properties`, folder structure | `feature/section1-uc1-project-setup` |
| 1 | UC2 | REST controller with GET, GET by id, POST, PUT by id, DELETE using `ResponseEntity` | `feature/section1-uc2-rest-controller` |
| 2 | UC1 | `EmployeePayrollDTO`, `EmployeePayrollModel`, `ResponseDTO` | `feature/section2-uc1-dto-model` |
| 2 | UC2 | `EmployeePayrollService`, logic moved out of the controller, constructor injection | `feature/section2-uc2-service-layer` |
| 2 | UC3 | `ArrayList` storage, full CRUD, 404 / 400 handling | `feature/section2-uc3-in-memory-storage` |
| - | Docs | This README and a CURL test script | `feature/docs-readme` |

## Project structure

```
EmployeePayrollApp/
├── pom.xml
├── README.md
├── curl-tests.sh
└── src
    ├── main
    │   ├── java/com/bridgelabz/employeepayrollapp
    │   │   ├── EmployeePayrollAppApplication.java
    │   │   ├── controller/EmployeePayrollController.java
    │   │   ├── dto/EmployeePayrollDTO.java
    │   │   ├── dto/ResponseDTO.java
    │   │   ├── exception/EmployeePayrollNotFoundException.java
    │   │   ├── exception/GlobalExceptionHandler.java
    │   │   ├── model/EmployeePayrollModel.java
    │   │   └── service/EmployeePayrollService.java
    │   └── resources/application.properties
    └── test/java/com/bridgelabz/employeepayrollapp
        ├── EmployeePayrollAppApplicationTests.java
        ├── controller/EmployeePayrollControllerTest.java
        ├── dto/EmployeePayrollDTOTest.java
        ├── dto/ResponseDTOTest.java
        ├── model/EmployeePayrollModelTest.java
        └── service/EmployeePayrollServiceTest.java
```

## How the layers work

```
Client (CURL / Postman)  ->  Controller  ->  Service  ->  ArrayList
                         <-  ResponseDTO <-
```

- **Controller**: receives the HTTP request and returns a `ResponseEntity<ResponseDTO>`. No business logic.
- **Service**: all the logic (create, read, update, delete, "id not found").
- **DTO**: data coming from the client, with validation rules.
- **Model**: the object stored in the list (DTO data + `id`).
- **GlobalExceptionHandler**: converts errors into clean JSON with the right status code.

## Endpoints

Base path: `/employeepayrollservice`

| Method | URL | Description | Success | Errors |
|---|---|---|---|---|
| GET | `/employeepayrollservice/get` | Get all records | 200 | - |
| GET | `/employeepayrollservice/get/{id}` | Get one record | 200 | 404 id not found, 400 id is not a number |
| POST | `/employeepayrollservice/create` | Create a record | 201 | 400 invalid / missing body |
| PUT | `/employeepayrollservice/update/{id}` | Update a record | 200 | 404 id not found, 400 invalid body |
| DELETE | `/employeepayrollservice/delete/{id}` | Delete a record | 200 | 404 id not found |

### Request body (POST and PUT)

```json
{"name":"Asha","salary":50000.0}
```

Validation rules:

- `name`: must not be blank and must have at least 3 characters
- `salary`: must be greater than 0

### Response body

Every response has the same shape:

```json
{
  "message": "Created successfully",
  "data": { "id": 1 }
}
```

## Setup and run

Requirements: **JDK 17 or newer** and **Maven 3.9+** (or an IDE such as IntelliJ / VS Code that can run Maven).

```bash
git clone <your-repository-url>
cd EmployeePayrollApp
mvn spring-boot:run
```

The server starts on `http://localhost:8080`.

## Run the tests

```bash
mvn test
```

The tests cover:

- **Controller**: with a Mockito mock of the service and MockMvc (positive cases, invalid input, missing ids, bad JSON, text instead of a number).
- **Service**: create / read / update / delete on the ArrayList, increasing ids, and the "not found" exception.
- **DTO**: validation rules for valid and invalid data, getters and setters.
- **Model** and **ResponseDTO**: constructors, getters and setters.

## CURL testing

Start the application first, then run these commands in a second terminal (Git Bash, Linux or macOS terminal).
On Windows CMD/PowerShell use `curl.exe` and write the JSON with escaped quotes, or just use Git Bash.

```bash
# 1. POST - create a record
curl -i -X POST http://localhost:8080/employeepayrollservice/create \
  -H "Content-Type: application/json" \
  -d '{"name":"Asha","salary":50000.0}'

# 2. GET all records
curl -i http://localhost:8080/employeepayrollservice/get

# 3. GET record by id
curl -i http://localhost:8080/employeepayrollservice/get/1

# 4. PUT - update record with id 1
curl -i -X PUT http://localhost:8080/employeepayrollservice/update/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Asha Rao","salary":65000.0}'

# 5. DELETE record with id 1
curl -i -X DELETE http://localhost:8080/employeepayrollservice/delete/1

# 6. Invalid input -> 400 Bad Request with the list of problems
curl -i -X POST http://localhost:8080/employeepayrollservice/create \
  -H "Content-Type: application/json" \
  -d '{"name":"","salary":-100.0}'

# 7. Nonexistent id -> 404 Not Found
curl -i http://localhost:8080/employeepayrollservice/get/99
curl -i -X DELETE http://localhost:8080/employeepayrollservice/delete/99

# 8. Extra checks: broken JSON and a text id -> 400
curl -i -X POST http://localhost:8080/employeepayrollservice/create -H "Content-Type: application/json" -d '{ not json'
curl -i http://localhost:8080/employeepayrollservice/get/abc
```

The same commands are in `curl-tests.sh` (`bash curl-tests.sh`).

## Git branching strategy

```
main
 └── develop
      ├── feature/section1-uc1-project-setup
      ├── feature/section1-uc2-rest-controller
      ├── feature/section2-uc1-dto-model
      ├── feature/section2-uc2-service-layer
      ├── feature/section2-uc3-in-memory-storage
      └── feature/docs-readme
```

For every use case: a feature branch is created from `develop`, the code and its tests are written, `mvn test` is run,
the work is committed, and the branch is merged back into `develop`. The next use case starts from the updated `develop`.

## Notes

- Storage is an `ArrayList`, so restarting the application clears the data. MySQL / JPA comes in a later assignment.
- Ids are never reused after a delete.
