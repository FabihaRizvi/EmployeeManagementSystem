# Employee Management System (EMS) - Project Documentation

## Project Overview
A backend REST API application built with Spring Boot to manage company employees, departments, roles, attendance, leaves, and assets secured with JWT based authentication and role based authorization.

### Technology Stack Used:
- **Language:** Java 17+
- **Framework:** Spring Boot 3
- **Database Access:** Spring Data JPA & Hibernate
- **Database:** PostgreSQL (Persistent Relational Database)
- **Token based Security:** JWT (OAuth2 Resource Server)
- **API Testing:** Postman 

---

## Project Architecture & Directory Structure
I followed the standard "N-Tier Architecture" to keep the code clean, modular, and easy to maintain. I divided the project into several packages (folders), and each has a specific role:

### 1. `model` (Entities)
This package contains the classes that directly map to the database tables using Hibernate/JPA. For example, `Employee.java` and `Asset.java`. I used annotations like `@Entity`, `@Table`, and `@ManyToOne` to define relationships between tables (like linking an Employee to a Department).

### 2. `dto` (Data Transfer Objects)
Instead of returning raw database entities to the user (which can expose sensitive details like passwords or create infinite loops in JSON), I created DTO classes. These act as filters. Only the required fields are passed back and forth between the client and the server. I also added basic validations here using annotations like `@NotBlank` and `@NotNull`.

### 3. `mapper`
This package contains helper classes whose only job is to convert `Model` objects into `DTO` objects, and vice versa. By keeping this translation logic separate, the service layer code remains clean and focused only on business rules.

### 4. `repository`
This layer handles all the database queries. Instead of writing long SQL queries manually, I used Spring Data JPA. By simply extending `JpaRepository`, Spring Boot automatically provided me with all the basic CRUD methods (save, findById, delete, etc.).

### 5. `service` & `service/impl` (Business Logic)
This is where the actual logic of the project lives. 
- I created a `BaseService<T, ID>` interface to standardize the CRUD operations across all modules.
- The `impl` folder contains the implementations. For example, in `AttendanceServiceImpl.java`, I wrote the logic to automatically calculate if an employee is "LATE" (if they check-in after 9:00 AM) or leaving early (if they check-out before 6:00 PM). All business rules are handled here, keeping the controllers clean.

### 6. `controller` (REST Endpoints)
This package contains the REST APIs that the frontend or Postman interacts with. I used `@RestController` and `@RequestMapping` to define the URL paths. The controllers receive the HTTP request, pass the data to the Service layer to process it, and then return the final result back to the user.

### 7. `exception` (Global Error Handling)
To prevent the application from crashing and showing messy HTML error pages when something goes wrong (like searching for an employee ID that doesn't exist), I created a `GlobalExceptionHandler.java`. It uses `@RestControllerAdvice` to automatically catch errors globally and return a proper JSON response with the correct HTTP status code (like 404 Not Found or 400 Bad Request).

---

## Security Implementation

### Authentication

- Users register and log in via `/api/auth` endpoints
- Passwords are hashed using **BCrypt** before storing in the database
- On successful login, two tokens are issued:
    - **Access Token** JWT, valid for 15 minutes, sent with every API request
    - **Refresh Token** UUID stored in database, valid for 7 days, used to silently get a new access token

### Authorization

- **Permission based system** each user has a set of specific permissions stored in the database
- Permissions are enforced using `@PreAuthorize` on every controller endpoint
- JWT token carries permissions as claims extracted automatically on each request
- Admin accounts can only be created by an existing Admin (not through public registration)


### Refresh Token Flow

```
Login → Access Token (15 min) + Refresh Token (7 days)
         ↓
Access Token expires
         ↓
Send Refresh Token → New Access Token + New Refresh Token (Rotating)
         ↓
Logout → Refresh Token deleted from database
```

**Rotating Refresh Token** every time a refresh is done, the old token is deleted and a new one is issued. This means a stolen token becomes invalid after first use.

## Implemented Modules
### 1. Auth

- Public registration (always EMPLOYEE role)
- Admin only registration for ADMIN and MANAGER roles
- Login with JWT token response
- Token refresh with rotation
- Logout

### 2. Employees

- Full CRUD operations
- **Soft Delete** employees are marked as `DELETED` instead of being removed from database
- Duplicate email and CNIC validation
- Manager assignment support

### 3. Departments & Roles

- Full CRUD with **Soft Delete** marked as `INACTIVE`
- Cannot delete a department or role that has active employees assigned
- Only ACTIVE departments and roles are returned in listings

### 4. Attendance

- Daily check-in and check-out
- Automatic status calculation:
    - After 9:00 AM → `LATE`
    - Before 6:00 PM checkout → `EARLY_DEPARTURE`
    - Otherwise → `PRESENT`
- **Employees can only manage their own attendance** enforced in service layer using JWT identity
- Admins and Managers can view all attendance records

### 5. Leave Management

- Employees and Managers can submit leave requests
- **Only Managers can approve or reject** enforced at both controller and service level
- Leave balance tracking per employee per leave type

### 6. Assets & Assignments

- Asset tracking with status (`AVAILABLE`, `IN_USE`)
- When assigned to employee → status automatically becomes `IN_USE`
- When returned → status automatically becomes `AVAILABLE`

### 7. Employee Documents

- File upload support for employee documents (CNIC, contracts, etc.)
- Files stored on server with path saved in database

---

## How to Run

**1. Clone the project and open in IntelliJ IDEA**

**2. Configure `src/main/resources/application-dev.properties`:**

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ems_db
spring.datasource.username=your_username
spring.datasource.password=your_password
jwt.secret=your_strong_secret_here
jwt.expiration-minutes=15
jwt.expiration-days=7
```

**3. Create PostgreSQL database:**

```sql
CREATE DATABASE ems_db;
```

**4. Run `EmsApplication.java`**
The server starts on port `8080`. Database tables are created automatically. Initial seed data (admin user, sample departments, roles, employees, leave types, assets) is inserted automatically on first run.

**5. Import Postman Collection:**
Import `EMS_API_Collection.json` into Postman. Set the `baseUrl` variable to `http://localhost:8080/api`. Hit **Login** first access and refresh tokens are saved automatically by the collection script.

---