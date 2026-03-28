# 🚀 Task Manager REST API

A production-style **Task Management backend application** built using **Java, Spring Boot, MySQL, Docker, and Docker Compose**.

This project demonstrates **REST API design, layered architecture, Spring Data JPA, exception handling, validation, pagination, filtering, and containerized deployment**.

---

## 📌 Features

- ✅ Create new task
- ✅ Get all tasks
- ✅ Filter tasks by status
- ✅ Update existing task
- ✅ Delete task
- ✅ Pagination + sorting
- ✅ Global exception handling
- ✅ Request validation
- ✅ MySQL persistence
- ✅ Dockerized app + database
- ✅ Docker Compose orchestration

---

## 🏗️ Tech Stack

- **Java 17**
- **Spring Boot 3**
- **Spring Data JPA**
- **MySQL 8**
- **Docker**
- **Docker Compose**
- **Maven**
- **Postman**
- **Swagger/OpenAPI**

---

## 📂 Project Architecture

```text
controller → service → repository → MySQL
```

### Layers
- **Controller** → Handles REST APIs
- **Service** → Business logic
- **Repository** → DB access using JPA
- **Entity** → DB table mapping
- **Exception Handler** → Centralized API error handling

---

## 🚀 API Endpoints

### Create Task
```http
POST /tasks
```

### Get All Tasks
```http
GET /tasks/all
```

### Get Tasks by Status
```http
GET /tasks/status/{status}
```

### Update Task
```http
PUT /tasks/{id}
```

### Delete Task
```http
DELETE /tasks/{id}
```

### Paginated Tasks
```http
GET /tasks/paginated?page=0&size=5&sortBy=createdAt
```

---

## 🐳 Run with Docker

### Build image
```bash
docker build -t taskmanager .
```

### Run with Docker Compose
```bash
docker compose up
```

---

## 🧪 Sample Request

```json
{
  "title": "Learn Docker",
  "description": "Containerize Spring Boot app",
  "status": "TODO"
}
```

---

## 💡 Key Backend Concepts Used

- Dependency Injection
- RESTful API Design
- Spring Data JPA Derived Queries
- Validation using `@Valid`
- Global Exception Handling
- JPA Lifecycle Hooks (`@PrePersist`)
- Docker Container Networking
- Persistent MySQL Volumes
- Pagination & Sorting

---

## 📈 Future Enhancements

- 🔐 Spring Security + JWT Authentication
- ⚡ Redis caching
- 📊 Task analytics dashboard
- 🔔 Email reminders / scheduler
- ☁️ Cloud deployment on Render / AWS

---

## 👨‍💻 Author

**Divyam Kalwar**  
Java Backend Developer | Spring Boot | SQL | Docker