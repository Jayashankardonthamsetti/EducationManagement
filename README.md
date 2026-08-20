# Education Management System

A Spring Boot REST API for managing student records using Java, Spring Boot, Spring Data JPA, MySQL, and Swagger/OpenAPI.

## Features

- Create student
- Get all students
- Get student by ID
- Update student
- Delete student
- Search students by name
- Pagination
- Sorting
- Request validation
- Global exception handling
- Custom student not found exception
- Swagger/OpenAPI documentation

## Technologies

- Java 21
- Spring Boot 4.1.0
- Spring Web MVC
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Swagger/OpenAPI
- Jakarta Validation
- Eclipse

## Project Structure

```text
src/main/java/com/example/education
├── controller
│   └── StudentController.java
├── service
│   └── StudentService.java
├── repository
│   └── StudentRepository.java
├── entity
│   └── Student.java
├── dto
│   ├── StudentRequestDTO.java
│   └── StudentResponseDTO.java
└── exception
    ├── GlobalExceptionHandler.java
    └── StudentNotFoundException.java