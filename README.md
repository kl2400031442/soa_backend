# Exam Flow Backend

A microservices-based online examination platform built using Java, Spring Boot, Spring Cloud, MySQL and React.

## Project Architecture

The backend consists of six independent microservices:

| Service            | Port | Responsibility                             |
| ------------------ | ---: | ------------------------------------------ |
| Eureka Server      | 8761 | Service Discovery                          |
| API Gateway        | 8080 | Centralized API Routing                    |
| Auth Service       | 8081 | Registration, Login and JWT Authentication |
| Exam Service       | 8082 | Exam and Question Management               |
| Submission Service | 8083 | Student Answer Submission                  |
| Evaluation Service | 8084 | Automated Evaluation and Results           |

## Technologies Used

- Java 21
- Spring Boot
- Spring Cloud
- Netflix Eureka
- Spring Cloud Gateway
- Spring Security
- JWT Authentication
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- JUnit 5 and Mockito
- Postman

## Key Features

- User registration and login
- JWT-based authentication
- Role-based access for Admin and Student
- Exam CRUD operations
- Question CRUD operations
- Student exam submissions
- Automated answer evaluation
- Result retrieval
- Eureka service discovery
- Load balancing using multiple Exam Service instances

## Load Balancing

Two Exam Service instances can run on ports 8082 and 8086.

Both instances register with Eureka. The API Gateway uses service discovery and load-balanced routing through `lb://EXAM-SERVICE`.

## Database Configuration

Separate MySQL databases are used:

- auth_db
- exam_db
- submission_db
- evaluation_db

## Running the Project

1. Start MySQL Server.
2. Start Eureka Server on port 8761.
3. Start Auth, Exam, Submission and Evaluation services.
4. Start API Gateway on port 8080.
5. Verify registered services at [http://localhost:8761](http://localhost:8761).
6. Import the provided Postman collection and execute API requests.

## Testing

JUnit 5 and Mockito unit tests are included for selected service components.

Integration testing and contract testing require separate implementation and execution. Refer to `TESTING-REVIEW3.md` for the current testing status and instructions.

Run tests from each service folder:

```bash
mvnw.cmd test
```

## API Testing

The repository includes a Postman collection for testing authentication, exams, questions, submissions and evaluations.

## Team

SOA Programming and Microservices Project
KL University

## Repository

[https://github.com/kl2400031442/soa_backend](https://github.com/kl2400031442/soa_backend)
