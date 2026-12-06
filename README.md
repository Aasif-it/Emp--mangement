# Employee Management System

A simple Employee Management System built using **Java, Spring Boot, Spring Data JPA, and MySQL**. This project helps manage employee records through RESTful APIs and demonstrates CRUD operations using a layered architecture.

## Features

- Add new employees
- Retrieve all employees
- Retrieve employee details by ID
- Update employee information
- Delete employee records
- RESTful API development
- Database integration using Spring Data JPA
- MySQL database management

## Tech Stack

- **Language:** Java
- **Backend Framework:** Spring Boot
- **ORM:** Spring Data JPA / Hibernate
- **Database:** MySQL
- **Build Tool:** Maven
- **API Testing:** Postman
- **IDE:** IntelliJ IDEA

## Project Structure

```text
EmployeeManagementSystem/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/employee/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       ├── repository/
│   │   │       ├── entity/
│   │   │       └── EmployeeManagementApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/employee-management-system.git
```

### 2. Open the Project

Open the cloned project in IntelliJ IDEA and import it as a Maven project.

### 3. Configure MySQL Database

Create a database in MySQL:

```sql
CREATE DATABASE employee_db;
```

Update your `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 4. Run the Application

Run `EmployeeManagementApplication.java` from IntelliJ IDEA.

Default server URL:

```text
http://localhost:8080
```

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employees` | Add Employee |
| GET | `/api/employees` | Get All Employees |
| GET | `/api/employees/{id}` | Get Employee By ID |
| PUT | `/api/employees/{id}` | Update Employee |
| DELETE | `/api/employees/{id}` | Delete Employee |

*Note: Update the API paths according to your actual controller mappings.*

## Learning Objectives

- Understanding Spring Boot architecture
- Implementing CRUD operations
- Understanding Entity, Repository, Service, and Controller layers
- Working with Spring Data JPA and Hibernate
- Integrating Spring Boot with MySQL
- Building and testing REST APIs

## Future Improvements

- Input validation
- Global exception handling
- Spring Security authentication
- Pagination and sorting
- API documentation using Swagger

## Author

**Your Name**

Java Backend Developer

