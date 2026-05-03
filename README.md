# Employee Management System (EMS) - Project Documentation

## Project Overview
This project is an Employee Management System (EMS) backend application built using Spring Boot. The main goal of this project is to manage company staff, their departments, roles, daily attendance, leave requests, and company assets. It provides a complete set of REST APIs that can be connected to any frontend application in the future.

### Technology Stack Used:
- **Language:** Java 17+
- **Framework:** Spring Boot 3
- **Database Access:** Spring Data JPA & Hibernate
- **Database:** PostgreSQL (Persistent Relational Database)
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

## Implemented Modules
Here is a summary of the features I developed for this project:

1. **Departments & Roles:** Allows creating company departments and defining different job roles.
2. **Employee Records:** A centralized module to add, update, and track employee details, including their assigned manager, department, and role.
3. **Attendance Tracking:** APIs for daily check-in and check-out. It automatically tracks the exact time and marks the status (On time, Late, or Early Departure) based on standard 9-to-6 office hours.
4. **Leave Management:** 
   - Employees can submit leave requests.
   - Managers can use a specific endpoint to approve or reject the request.
   - It also tracks the available leave balance for employees to ensure they don't exceed their limit.
5. **Asset Assignment:** Tracks company equipment (like laptops or phones). When an asset is assigned to an employee, its status automatically changes to "IN_USE", and when it is returned, it becomes "AVAILABLE" again.
6. **Employee Documents:** Stores references (file paths/URLs) to important employee files like CNICs or employment contracts.

---

## How to Test the Project
- Update the `application.properties` with your PostgreSQL credentials.
- Run the main `EmsApplication.java` file in the IDE. The server will start on port `8080`.
- I have generated a **Postman Collection file (`EMS_API_Collection.json`)** containing all the necessary variables and endpoints. You can import this file directly into Postman to test all the features with one click.
