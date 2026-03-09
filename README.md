# Task Manager API

A backend REST API built using **Spring Boot** and **PostgreSQL** for managing tasks.

## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven

## Project Architecture

The application follows a layered architecture:

Controller → Service → Repository → Database

```
Client
   ↓
Controller
   ↓
Service
   ↓
Repository
   ↓
PostgreSQL
```

## Features

- Create tasks
- Fetch tasks
- Update tasks
- Delete tasks
- PostgreSQL database integration

## API Endpoints

| Method | Endpoint | Description |
|------|------|------|
| POST | /tasks | Create a new task |
| GET | /tasks | Fetch all tasks |
| PUT | /tasks/{id} | Update a task |
| DELETE | /tasks/{id} | Delete a task |

## Running the Project Locally

### 1️⃣ Clone the repository

```
git clone https://github.com/Akash-925/task-manager-api.git
```

### 2️⃣ Navigate to the project

```
cd task-manager-api
```

### 3️⃣ Create PostgreSQL database

```
taskdb
```

### 4️⃣ Configure database connection

Update `application.yml`

```
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/taskdb
    username: postgres
    password: postgres
```

### 5️⃣ Run the application

```
mvn spring-boot:run
```

Server runs at:

```
http://localhost:8080
```

## Future Improvements

- DTO layer
- Global exception handling
- Pagination support
- Redis caching
- JWT authentication
- Docker containerization
