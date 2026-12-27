# Student Management System

## Spring Framework | Java 17 | Maven

A console-based Student Management System developed using
Java and the Spring Framework.

### Java-Based Configuration

The project uses @Configuration and @ComponentScan to configure the Spring application context and discover Spring-managed components.

## Technologies Used

- Java 17
- Spring Framework 6
- Apache Maven
- Eclipse IDE
- Java Collections (ArrayList)
- Git and GitHub

## Features

- Register students
- View all students
- Search students by ID
- Update student details
- Delete student records
- Validate student information
- Prevent duplicate student IDs and emails
- Handle missing student records

## Student Fields

| Field | Description |
|---|---|
| id | Unique student ID |
| fullName | Student's full name |
| email | Student's email address |
| course | Enrolled course |
| age | Student's age |

## Project Architecture

Main.java
    |
    v
Spring ApplicationContext
    |
    v
StudentService
    |
    v
StudentRepository
    |
    v
InMemoryStudentRepository
    |
    v
ArrayList<Student>

## Project Structure

src/main/java/com/training/student/

- Main.java
- model/Student.java
- repository/StudentRepository.java
- repository/InMemoryStudentRepository.java
- service/StudentService.java
- config/AppConfig.java

## Spring Concepts Implemented

### Inversion of Control

Spring manages the creation and lifecycle of application objects.

### Dependency Injection

Spring provides the StudentRepository dependency to StudentService.

### Spring Beans

Repository and service objects are managed by the Spring container.

### Java-Based Configuration

The project demonstrates configuration using
@Configuration and @Bean.

### Component Scanning

The project also demonstrates automatic bean discovery using
@ComponentScan, @Repository, and @Service.

## Validation Rules

- Student ID must be positive.
- Student name must contain at least two characters.
- Email must have a valid format.
- Course is required.
- Age must be between 16 and 100.
- Duplicate IDs and emails are rejected.

## How to Run

1. Install JDK 17 and Maven.
2. Clone the repository.
git clone https://github.com/vanaja-dasari/student-management-system-spring-framework.git
4. Import the project into Eclipse as a Maven project.
5. Update Maven dependencies.
6. Open Main.java.
7. Run as Java Application.
8. View results in the Eclipse Console.

## Project Limitations

- Student records are stored in memory.
- Data is reset when the application restarts.
- This project does not use Spring Boot.
- No database or REST API is used.

## Console Output Screenshots

### 1. Add and View Students
![Add and View](screenshots/spring-add-view.png.png)

### 2. Delete Student
![Delete Student](screenshots/spring-delete.png.png)

### 3. Search Student
![Search Student](screenshots/spring-search.png.png)

### 4. Update Student
![Update Student](screenshots/spring-update.png.png)

### 5. Validation
![Validation](screenshots/spring-validation.png.png)

## Author

Dasari Vanaja


