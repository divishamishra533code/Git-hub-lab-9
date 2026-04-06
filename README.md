# Global Exception Handling using @ControllerAdvice in Spring Boot

## Overview

This project demonstrates the implementation of global exception handling in a Spring Boot REST API using `@ControllerAdvice`. It improves the readability and usability of API responses by replacing technical error messages with structured and user-friendly responses.

The application simulates a university system that provides student details. It handles invalid student IDs and incorrect input formats using custom exceptions.

## Objectives

* Implement centralized exception handling using `@ControllerAdvice`
* Create custom exceptions for specific error scenarios
* Return structured and consistent JSON error responses
* Improve API usability and maintainability

## Technologies Used

* Java 17
* Spring Boot
* Spring Web
* Maven
* Postman

## Project Structure

```
com.example.studentapp
│
├── controller
│   └── StudentController.java
│
├── exception
│   ├── StudentNotFoundException.java
│   ├── InvalidInputException.java
│   └── GlobalExceptionHandler.java
│
├── model
│   └── Student.java
│
├── service
│   └── StudentService.java
│
└── StudentAppApplication.java
```

## Features

* Custom exception: `StudentNotFoundException`
* Custom exception: `InvalidInputException`
* Centralized exception handling using `@ControllerAdvice`
* Structured JSON error responses with timestamp, message, and status code
* REST API for retrieving student details

## API Endpoint

### Get Student by ID

```
GET /student/{id}
```

## Exception Handling

### Student Not Found

* Triggered when a student ID does not exist
* Returns HTTP 404 (Not Found)

### Invalid Input

* Triggered when the input is not a valid number
* Returns HTTP 400 (Bad Request)

## How to Run

1. Clone the repository

```
git clone <repository-url>
```

2. Navigate to the project directory

```
cd studentapp
```

3. Run the application

```
mvn spring-boot:run
```

4. Test using Postman

---

## Output

### 1. Valid Request

**Request:**

```
GET /student/1
```

**Response:**

```json
{
  "id": 1,
  "name": "Divisha",
  "department": "CSE"
}
```

---

### 2. Invalid Student ID

**Request:**

```
GET /student/10
```

**Response:**

```json
{
  "timestamp": "2026-04-06T21:10:00",
  "message": "Student with ID 10 not found",
  "statusCode": 404
}
```

---

### 3. Invalid Input Format

**Request:**

```
GET /student/abc
```

**Response:**

```json
{
  "timestamp": "2026-04-06T21:12:00",
  "message": "Invalid input: ID must be a number",
  "statusCode": 400
}
```

---

## Expected Outcome

* Clear and user-friendly error messages
* Consistent API response structure
* Improved debugging and user experience

## Conclusion

The use of `@ControllerAdvice` in Spring Boot enables centralized exception handling, reducing code duplication and improving the clarity of API responses. Custom exceptions allow better control over error scenarios, making applications more robust and maintainable.

## Note

This project is intended for academic and educational purposes.
