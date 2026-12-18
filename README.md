# Employee Management & Payroll System

A Java-based backend application developed using Spring Boot, Spring Data JPA, Spring Security, and MySQL.

## Project Overview

The Employee Management & Payroll System is designed to manage employee information, departments, attendance records, and payroll details through RESTful APIs.

## Features

- Employee Management – Create, retrieve, update, and delete employee records.
- Department Management – Manage department information.
- Attendance Management – Maintain employee attendance records.
- Payroll Management – Manage salary details and calculate net salary.
- User Authentication – User registration and HTTP Basic Authentication.
- Password Security – Passwords are encrypted using BCrypt.

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- MySQL
- Maven
- Postman
- Git & GitHub

## Project Structure

```text
src/main/java/com/ems/employee/
├── config/
├── controller/
├── entity/
├── repository/
├── service/
└── EmployeeManagementSystemApplication.java
```

## API Endpoints

| Module | Endpoint |
|---|---|
| Authentication | `/api/auth/register` |
| Employees | `/api/employees` |
| Departments | `/api/departments` |
| Attendance | `/api/attendance` |
| Payroll | `/api/payroll` |

**Supported operations:** GET, POST, PUT, DELETE for the management modules.

## Payroll Calculation

Net Salary is calculated using:

`Net Salary = Basic Salary + Allowances - Deductions`

## Database Configuration

This project uses MySQL.

Create a database named `employee_management` and configure your local `application.properties` file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_management
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace the username, password, and port with your local MySQL settings.

**Important:** Do not upload your actual database credentials to GitHub.

## How to Run the Project

1. Install Java 17 or later.
2. Install MySQL.
3. Create the `employee_management` database.
4. Configure `application.properties`.
5. Open the project in a terminal.
6. Run:

```bash
mvn spring-boot:run
```

The application runs at:

`http://localhost:8080`

## Authentication

Register a user using:

`POST /api/auth/register`

Protected API endpoints require HTTP Basic Authentication using the registered username and password.

## Testing

REST APIs were tested using Postman, including CRUD operations and authentication.

## Author

**Srihari Vadagala**

GitHub: https://github.com/srihari370

LinkedIn: https://www.linkedin.com/in/srihari-vadagala