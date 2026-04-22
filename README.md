# Primetrade Backend API

A secure and scalable REST API built with Spring Boot, featuring JWT Authentication and Role-Based Access Control.

## Tech Stack

- Java 17+ / Spring Boot 3.x
- Spring Security + JWT
- MySQL Database
- Lombok
- Maven

## Features

- User Registration & Login with JWT Authentication
- Password Hashing with BCrypt
- Role-Based Access Control (USER / ADMIN)
- CRUD APIs for Task Management
- API Versioning (/api/v1)
- Input Validation & Error Handling
- CORS Configuration

## Project Structure
src/main/java/backend/taskmanagerbackend/
├── config/
│   ├── JwtUtil.java
│   ├── JwtFilter.java
│   └── SecurityConfig.java
├── controller/
│   ├── AuthController.java
│   └── TaskController.java
├── model/
│   ├── User.java
│   └── Task.java
├── repository/
│   ├── UserRepository.java
│   └── TaskRepository.java
├── service/
│   ├── AuthService.java
│   └── TaskService.java
└── dto/
├── RegisterRequest.java
├── LoginRequest.java
├── AuthResponse.java
└── TaskRequest.java

## Setup Instructions

### Prerequisites
- Java 17+
- MySQL
- Maven

### Database Setup
```sql
CREATE DATABASE primetrade_db;
```

### Configuration
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/primetrade_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### Run the Application
```bash
mvn spring-boot:run
```

Server starts at: `http://localhost:8080/api/v1`

## API Endpoints

### Auth APIs
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/v1/auth/register | Register new user |
| POST | /api/v1/auth/login | Login and get JWT token |

### Task APIs (JWT Required)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/v1/tasks | Create new task |
| GET | /api/v1/tasks | Get my tasks |
| GET | /api/v1/tasks/all | Get all tasks (Admin) |
| PUT | /api/v1/tasks/{id} | Update task |
| DELETE | /api/v1/tasks/{id} | Delete task |

## Authentication

All protected endpoints require JWT token in header:
Authorization: Bearer YOUR_JWT_TOKEN

## Roles

| Role | Access |
|------|--------|
| USER | Own tasks only |
| ADMIN | All tasks |

## Scalability Notes

- Stateless JWT authentication enables horizontal scaling
- HikariCP connection pooling for database efficiency
- Modular structure supports microservices migration
- Redis caching can be added for frequently accessed data
- Docker containerization ready
- Load balancer compatible (no session state)

## API Documentation

Postman Collection included in repository: `Primetrade-API.postman_collection.json`

