<h1 align="center">Welcome to Task Management System 👋</h1>
<p>
  <img alt="Version" src="https://img.shields.io/badge/version-0.0.1-blue.svg?cacheSeconds=2592000" />
</p>

> ## 📌 Project Overview

The **Task Management System** is a scalable full-stack web application developed using:

- 🔹 **Spring Boot** (Backend)
- 🔹 **React + Vite** (Frontend)
- 🔹 **MySQL Database**
- 🔹 **JWT Authentication**
- 🔹 **Role-Based Access Control (USER / ADMIN)**

This project demonstrates secure backend architecture, authentication best practices, REST API design, and frontend integration.

---

## ✨ Features

### 🔐 Authentication & Security
- User Registration & Login
- Password hashing using BCrypt
- JWT-based Stateless Authentication
- Role-Based Authorization
- Protected API routes

### 📋 Task Management
- Create Tasks
- Update Tasks
- Delete Tasks
- View Tasks (User-specific / Admin-wide)
- Mark tasks as completed

### 📖 API Documentation
- Swagger UI integration
- RESTful API design
- Proper HTTP status codes
- Global exception handling

---

## 🏗 Tech Stack

### Backend
- Spring Boot 4
- Spring Security
- JWT (io.jsonwebtoken)
- Spring Data JPA
- MySQL
- Swagger (OpenAPI)

### Frontend
- React
- Vite
- Fetch API
- Custom CSS UI
- Show/Hide password feature

---

## ⚙️ Installation & Setup

---

### 2️⃣ Backend Setup

</>Bash
cd backend
mvn spring-boot:run

Backend runs at: 
</>Code
http://localhost:8080

Swagger UI: 
</>Code
http://localhost:8080/swagger

### 3️⃣ Frontend Setup

</>Bash
cd frontend
npm install
npm run dev

Frontend runs at:
</>Code
http://localhost:5173


### 📡 API Endpoints

## 🔑 Authentication

- POST /api/v1/auth/register

- POST /api/v1/auth/login

## 📋 Tasks

- GET /api/v1/tasks

- POST /api/v1/tasks

- PUT /api/v1/tasks/{id}

- DELETE /api/v1/tasks/{id}


### 🔐 Authentication Flow

- User registers or logs in.

- Backend validates credentials.

- JWT token is generated.

- Frontend stores token in localStorage.

- Protected APIs require Authorization: Bearer <token> header.


### 📈 Scalability & Design

- Stateless JWT authentication (horizontal scaling ready)

- Modular layered architecture

- Easy conversion to microservices

- Redis caching ready

- Docker deployment ready

- Database indexing supported


### 🎯 Key Learning Outcomes

- Secure backend API development

- JWT & Spring Security implementation

- Role-Based Access Control

- REST API best practices

- Frontend-backend integration

- Clean and scalable code structure


### 1️⃣ Clone Repository

```bash
git clone https://github.com/rushiwakode/TaskManagementSystem.git
cd TaskManagementSystem


## Author

👤 **Rushikesh Parmeshwar Wakode**

* Github: [@rushiwakode](https://github.com/rushiwakode)
* LinkedIn: [@rushikesh-wakode](https://linkedin.com/in/rushikesh-wakode)

## Show your support

Give a ⭐️ if this project helped you!

***
_This README was generated with ❤️ by [readme-md-generator](https://github.com/kefranabg/readme-md-generator)_