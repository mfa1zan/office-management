# Office Management System

A backend mini-project built with **Java and Spring Boot** to manage employees and departments. This was my first Java project, developed as a practical way to understand Java, Spring Boot, REST APIs, and database integration.

> **Note:** This project does not have a frontend or graphical user interface (UI). All API endpoints can be tested using Postman or another API testing tool.

## Tech Stack

- **Language:** Java 25
- **Framework:** Spring Boot 4.2.0
- **Build Tool:** Maven
- **Database:** MySQL
- **ORM:** Hibernate / Spring Data JPA
- **API Testing:** Postman

## Features

### Employee Management
- Create a new employee.
- Retrieve all employees.
- Retrieve an employee by ID.
- Update employee information.
- Delete an employee.
- Assign an employee to a department.
- Every employee must belong to a department.

### Department Management
- Create a department.
- Retrieve all departments.
- Retrieve a department by ID.
- Update department information.
- Delete a department.
- Retrieve all employees belonging to a specific department.

### Entity Relationships

The project implements a bidirectional **One-to-Many / Many-to-One** relationship between Department and Employee.

- One department can have multiple employees.
- Each employee belongs to one department.
- The `employees` table contains `department_id` as a foreign key referencing `departments.id`.
- JPA annotations are used to manage the relationship.

## Project Architecture

The application follows a layered architecture:

```text
src/main/java/com/example/office_management/

├── controller/
│   ├── EmployeeController.java
│   └── DepartmentController.java
│
├── service/
│   ├── EmployeeService.java
│   └── DepartmentService.java
│
├── repository/
│   ├── EmployeeRepository.java
│   └── DepartmentRepository.java
│
├── entity/
│   ├── Employee.java
│   └── Department.java
│
└── OfficeManagementApplication.java
```

### Request Flow

```text
Client (Postman)
      |
      v
  Controller
      |
      v
   Service
      |
      v
  Repository
      |
      v
 Spring Data JPA / Hibernate
      |
      v
    MySQL
```

## Getting Started

### Prerequisites

Make sure you have installed:

- Java 25 or a compatible JDK.
- MySQL Server.
- Maven (optional, as the project includes Maven Wrapper).
- Postman or another API testing tool.

### 1. Clone the Repository

```bash
git clone YOUR_REPOSITORY_URL
cd office-management
```

### 2. Create the Database

Open MySQL and execute:

```sql
CREATE DATABASE office_management;
```

### 3. Configure Database Connection

Open:

`src/main/resources/application.yaml`

Configure your MySQL credentials:

```yaml
spring:
  application:
    name: office-management

  datasource:
    url: jdbc:mysql://localhost:3306/office_management
    username: root
    password: YOUR_MYSQL_PASSWORD
    driver-class-name: com.mysql.cj.jdbc.Driver

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

Replace `YOUR_MYSQL_PASSWORD` with your actual MySQL password.

**Note:** `ddl-auto: update` allows Hibernate to update the database schema based on the entity mappings. For production environments, use a controlled database migration strategy instead.

### 4. Run the Application

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The application should start at:

`http://localhost:8080`

## API Endpoints

All endpoints use the base URL:

`http://localhost:8080`

### Employee APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employees` | Create employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |
| PUT | `/api/employees/{employeeId}/department/{departmentId}` | Assign department |

### Department APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/departments` | Create department |
| GET | `/api/departments` | Get all departments |
| GET | `/api/departments/{id}` | Get department by ID |
| PUT | `/api/departments/{id}` | Update department |
| DELETE | `/api/departments/{id}` | Delete department |
| GET | `/api/departments/{id}/employees` | Get employees by department |

## Testing with Postman

This is a backend-only project, so Postman is used to interact with the application.

### Create a Department

**POST** `/api/departments`

Request Body (JSON):

```json
{
    "name": "Development"
}
```

### Create an Employee

**POST** `/api/employees`

Request Body (JSON):

```json
{
    "name": "Faizan",
    "email": "faizan@example.com",
    "salary": 180000,
    "department": {
        "id": 1
    }
}
```

The department ID must belong to an existing department.

### Get All Employees

**GET** `/api/employees`

### Assign an Employee to a Department

**PUT** `/api/employees/1/department/2`

No request body is required.

### Get Employees by Department

**GET** `/api/departments/1/employees`

This returns all employees belonging to department ID `1`.

## What I Learned

Through this project, I gained practical experience with:

- Java fundamentals and Object-Oriented Programming.
- Spring Boot application structure.
- Inversion of Control (IoC) and Dependency Injection (DI).
- Constructor-based dependency injection.
- REST API development.
- HTTP methods: GET, POST, PUT, and DELETE.
- Controller, Service, and Repository layers.
- Spring Data JPA and Hibernate.
- Entity mapping and database relationships.
- One-to-Many and Many-to-One relationships.
- MySQL database integration.
- Testing REST APIs using Postman.

## Project Status

**Completed — Core CRUD operations and Employee–Department relationships are implemented.**

This project was primarily developed for learning purposes. It does not currently include a frontend, authentication, authorization, or production-level error handling.

---

*My first Java and Spring Boot project — a practical step toward becoming more comfortable with backend development.*
