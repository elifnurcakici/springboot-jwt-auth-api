# Spring Boot JWT Authentication API

This project is a secure REST API built with **Spring Boot** that implements JWT authentication, refresh tokens and role-based authorization.
I developed this project to deepen my backend development skills and to better understand how real-world authentication and security mechanisms work in production-level applications.

Rather than being a simple tutorial project, this repository reflects a hands-on approach to building a secure backend system with clean architecture and modern best practices.

---

## Tech Stack

* Java 17
* Spring Boot
* Spring Security
* JWT (Access & Refresh Token)
* MySQL
* Docker & Docker Compose
* Maven

---

## What This Project Does

This API provides a complete authentication and authorization flow:

* User registration and login
* JWT-based authentication
* Refresh token mechanism
* Role-based authorization (ADMIN / USER)
* Protected endpoints with Spring Security
* MySQL database integration
* Dockerized environment for easy setup
* Environment variable based secret management

The goal was to simulate a real backend service structure that could be used in a production environment.

---

## Authentication Flow

1. User registers or logs in
2. Server generates:

    * Access Token (short-lived)
    * Refresh Token (long-lived)
3. Access token is used for protected endpoints
4. When access token expires → refresh token generates a new one
5. System remains stateless and secure

This flow mimics modern authentication systems used in real applications.

---

## Project Structure

```
src/main/java/com/example/
│
├── auth/          → authentication & JWT logic
├── config/        → security configuration
├── user/          → user entity & repository
├── product/       → protected product endpoints
│
└── resources/
    └── application.properties
```

I tried to keep the project structure clean and understandable, separating authentication, configuration and domain logic.

---

## 🐳 Running with Docker (Recommended)

You can run the entire project with a single command using Docker.

Clone the repository:

```bash
git clone https://github.com/yourusername/springboot-jwt-auth-api.git
cd springboot-jwt-auth-api
```

Create environment file:

```bash
cp .env.example .env
```

Start containers:

```bash
docker compose up --build
```

Application will run at:

```
http://localhost:8080
```

---

## 💻 Running Locally (Without Docker)

Set environment variables:

```bash
export DB_URL=jdbc:mysql://localhost:3306/quickstart
export DB_USERNAME=root
export DB_PASSWORD=yourpassword
export JWT_SECRET=your-secret-key
```

Run:

```bash
mvn spring-boot:run
```

---

## 🔐 API Endpoints

### Authentication

```
POST /auth/register
POST /auth/login
POST /auth/refresh
```

### User

```
GET /users/me
```

### Product (Protected)

```
GET /products
POST /products (ADMIN only)
```

---

## 🔒 Security Notes

* Passwords are hashed using BCrypt
* Stateless JWT authentication
* Refresh token rotation implemented
* Role-based authorization
* Secrets stored via environment variables
* Docker-ready secure configuration

---

## Why I Built This Project

I built this project to strengthen my backend development skills and to better understand:

* How JWT authentication works internally
* How refresh token mechanisms are implemented
* How role-based authorization is structured
* How secure backend APIs are designed
* How Docker is used to run full-stack backend environments

This repository reflects my hands-on learning journey in backend development and secure API design.

---

## 👩‍💻 Author

**Elif Nur Çakıcı**
Backend Developer focused on Java & Spring Boot
