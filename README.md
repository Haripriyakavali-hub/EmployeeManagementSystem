# EmployeeManagementSystem

A **Employee Management System** built with **Java 21**, **Spring Boot 3.3**, **Thymeleaf**, **Bootstrap 5**, **Spring Data JPA**, **Hibernate**, **Spring Security 6**, **MySQL**, and **Swagger OpenAPI**.

---

## Key Features

- 🔐 **Spring Security 6 Authentication & Authorization**:
  - Role-based Access Control (RBAC): `ROLE_ADMIN` (Full CRUD) and `ROLE_EMPLOYEE` (View Only).
  - Form-based Login & Registration with BCrypt password hashing.
  - Custom Access Denied (`403`) and Error (`404`, `500`) pages.
- 📊 **Interactive Dashboard**:
  - Live KPI metrics (Total Employees, Active Departments, Average Compensation).
  - Department distribution breakdown & recent hire logs.
- 👥 **Employee Directory**:
  - Full CRUD operations (Add, Edit, View Profile, Delete).
  - Search by Name, Email, or Designation.
  - Filter by Department.
  - Server-side Pagination & Sorting.
- 🏢 **Department Management**:
  - Full CRUD for organizational departments.
  - Safe deletion checks (prevents deleting departments with active staff).
- 🚀 **REST API & Swagger OpenAPI**:
  - Swagger UI accessible at `/swagger-ui.html`.
  - JSON REST endpoints for integration with mobile apps or external services.

---

## Prerequisites

1. **Java JDK 21** or later installed.
2. **Apache Maven 3.8+** installed.
3. **MySQL Server 8.0+** running locally on port `3306`.
4. **Spring Tool Suite (STS)** or any Java IDE (Eclipse / IntelliJ IDEA).

---

## Configure MySQL and start the application

Run MySQL on `localhost:3306`. Create the `employee_db` schema and grant a dedicated local account access to update its tables and data. The configured URL also supports automatic database creation if the account has permission. To change the endpoint, set `SPRING_DATASOURCE_URL` without embedding credentials in the URL.

| Environment variable | When needed | Purpose |
| --- | --- | --- |
| `DB_USERNAME` | Every start | Local MySQL account |
| `DB_PASSWORD` | Every start | MySQL account password |
| `INITIAL_ADMIN_PASSWORD` | Empty users table | First administrator, with full management access |
| `INITIAL_EMPLOYEE_PASSWORD` | Empty users table | First employee, with read access |

Choose unique passwords for the two initial accounts. Find their usernames in [DataInitializer.java](src/main/java/com/example/employeemanagement/config/DataInitializer.java). The application creates roles, departments and sample employees during setup. It stores only BCrypt hashes of account passwords. Public registration always grants employee access.

From the directory containing `pom.xml`, use PowerShell 7 to prompt for values without recording passwords in your command history.

```powershell
$env:DB_USERNAME = Read-Host "MySQL username"
$env:DB_PASSWORD = Read-Host "MySQL password" -MaskInput
# For an empty users table, also run these two commands
$env:INITIAL_ADMIN_PASSWORD = Read-Host "Initial administrator password" -MaskInput
$env:INITIAL_EMPLOYEE_PASSWORD = Read-Host "Initial employee password" -MaskInput
mvn spring-boot:run
```

Open [the application](http://localhost:8081) or [Swagger UI](http://localhost:8081/swagger-ui.html). Run `mvn clean verify` to compile, test and package the application.

[.env.example](.env.example) lists the variable names. Spring Boot does not load a local `.env` file automatically. Supply variables in the launching process or your private IDE run configuration. Keep credentials out of shared launch files and Git.

Close the shell after use. Omit both initial password variables on subsequent starts with existing users. Changing these variables does not reset existing passwords. If you previously ran the application with published or shared credentials, change those passwords in MySQL and the affected application accounts. Review existing administrator assignments as well.

---

## Importing & Running in Spring Tool Suite (STS)

1. Open **Spring Tool Suite (STS)**.
2. Click **File -> Import...**
3. Select **Maven -> Existing Maven Projects** and click **Next**.
4. Select the cloned project directory.
5. Ensure `pom.xml` is selected and click **Finish**.
6. In **Run Configurations → Spring Boot App → Environment**, set the variables listed above in a private configuration and click **Run**.
7. Open [the application](http://localhost:8081) or [Swagger UI](http://localhost:8081/swagger-ui.html).

---

## Project Structure Overview

```
EmployeeManagementSystem/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   ├── java/com/example/employeemanagement/
    │   │   ├── EmployeeManagementApplication.java
    │   │   ├── config/DataInitializer.java
    │   │   ├── controller/
    │   │   │   ├── AuthController.java
    │   │   │   ├── DepartmentController.java
    │   │   │   ├── EmployeeController.java
    │   │   │   ├── EmployeeRestController.java
    │   │   │   └── HomeController.java
    │   │   ├── dto/
    │   │   │   ├── DepartmentDTO.java
    │   │   │   ├── EmployeeDTO.java
    │   │   │   └── UserRegistrationDTO.java
    │   │   ├── entity/
    │   │   │   ├── Department.java
    │   │   │   ├── Employee.java
    │   │   │   ├── Role.java
    │   │   │   └── User.java
    │   │   ├── exception/
    │   │   │   ├── DuplicateResourceException.java
    │   │   │   ├── GlobalExceptionHandler.java
    │   │   │   └── ResourceNotFoundException.java
    │   │   ├── repository/
    │   │   │   ├── DepartmentRepository.java
    │   │   │   ├── EmployeeRepository.java
    │   │   │   ├── RoleRepository.java
    │   │   │   └── UserRepository.java
    │   │   ├── security/
    │   │   │   ├── CustomUserDetails.java
    │   │   │   ├── CustomUserDetailsService.java
    │   │   │   └── SecurityConfig.java
    │   │   └── service/
    │   │       ├── DepartmentService.java
    │   │       ├── EmployeeService.java
    │   │       ├── UserService.java
    │   │       └── impl/
    │   │           ├── DepartmentServiceImpl.java
    │   │           ├── EmployeeServiceImpl.java
    │   │           └── UserServiceImpl.java
    │   └── resources/
    │       ├── application.properties
    │       ├── static/
    │       │   ├── css/style.css
    │       │   └── js/main.js
    │       └── templates/
    │           ├── access-denied.html
    │           ├── dashboard.html
    │           ├── login.html
    │           ├── register.html
    │           ├── departments/
    │           │   ├── form.html
    │           │   └── list.html
    │           ├── employees/
    │           │   ├── detail.html
    │           │   ├── form.html
    │           │   └── list.html
    │           ├── error/
    │           │   ├── 404.html
    │           │   └── 500.html
    │           └── fragments/
    │               └── layout.html
```
