
<div align="center">

# Course Registration System

### Backend | REST API

A Spring Boot application for managing courses and student enrollments.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)

[Live Application](YOUR_VERCEL_URL) •
[Frontend Repository](YOUR_FRONTEND_GITHUB_URL) •
[Backend API](YOUR_RENDER_URL)

</div>

---

## Table of Contents

- [About the Project](#about-the-project)
- [Features](#features)
- [Architecture](#architecture)
- [API Endpoints](#api-endpoints)
- [Database Design](#database-design)
- [Getting Started](#getting-started)
- [Deployment](#deployment)
- [What I Learned](#what-i-learned)
- [Author](#author)

---

## About the Project

I developed this Course Registration System to improve my practical knowledge of Java, Spring Boot, REST APIs, and database integration.

The backend handles course information and student enrollments. It communicates with the React frontend through REST APIs and stores the application data in a MySQL database.

This project helped me understand how the frontend, backend, and database work together in a full-stack application.

## Features

- Retrieve available courses
- Register students for courses
- Retrieve enrolled student details
- Store course and student information
- REST API integration with React
- Layered backend architecture
- Cloud database connectivity

## Architecture

```mermaid
flowchart TD
    A[React Frontend] <-->|REST API| B[Spring Boot Controller]
    B <--> C[Service Layer]
    C <--> D[Repository Layer]
    D <--> E[(MySQL Database)]

    style A fill:#61DAFB,color:#000
    style B fill:#6DB33F,color:#fff
    style C fill:#6DB33F,color:#fff
    style D fill:#6DB33F,color:#fff
    style E fill:#4479A1,color:#fff
```

The application follows a layered architecture to keep the code organized and maintainable.

<details>
<summary><b>View Project Structure</b></summary>

<br>

```text
course-registration-backend/
├── src/
│   └── main/
│       ├── java/
│       │   └── com.Course_Regestration_System_Application/
│       │       ├── Controller/
│       │       │   └── CourseController.java
│       │       ├── Model/
│       │       │   ├── Course.java
│       │       │   └── CourseRegistry.java
│       │       ├── Repo/
│       │       │   ├── CourseRepo.java
│       │       │   └── CourseRegistryRepo.java
│       │       └── Serviece/
│       │           └── CourseService.java
│       └── resources/
│           └── application.properties
├── pom.xml
├── Dockerfile
└── README.md
```

</details>

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/courses` | Retrieve available courses |
| GET | `/courses/enrolled` | Retrieve enrolled students |
| POST | `/course/register` | Register a student |

<details>
<summary><b>GET - Available Courses</b></summary>

<br>

**Endpoint**

```http
GET /courses
```

**Example Response**

```json
[
  {
    "courseId": 1,
    "courseName": "Java Full Stack",
    "trainer": "Arun",
    "durationInWeeks": "12"
  }
]
```

</details>

<details>
<summary><b>POST - Course Registration</b></summary>

<br>

**Endpoint**

```http
POST /course/register
```

**Request Parameters**

| Parameter | Type | Required |
|-----------|------|----------|
| name | String | Yes |
| email | String | Yes |
| course | String | Yes |

**Example Request**

```bash
curl -X POST "http://localhost:8080/course/register" \
  --data-urlencode "name=Demo Student" \
  --data-urlencode "email=student@example.com" \
  --data-urlencode "course=Java"
```

**Example Response**

```text
Congratulations! Demo Student Enrollment Successful for Java
```

</details>

<details>
<summary><b>GET - Enrolled Students</b></summary>

<br>

**Endpoint**

```http
GET /courses/enrolled
```

**Example Response**

```json
[
  {
    "id": 1,
    "name": "Demo Student",
    "emailId": "student@example.com",
    "courseName": "Java"
  }
]
```

</details>

## Database Design

```mermaid
erDiagram
    COURSE {
        int courseId PK
        string courseName
        string trainer
        string durationInWeeks
    }

    COURSE_REGISTRY {
        int id PK
        string name
        string emailId
        string courseName
    }
```

The CourseRegistry entity stores the selected course name. The current implementation does not use a foreign key relationship between these entities.

## Getting Started

### Prerequisites

- Java JDK (matching pom.xml)
- MySQL
- Git
- IntelliJ IDEA or Eclipse
- Maven Wrapper

### 1. Clone the Repository

```bash
git clone YOUR_BACKEND_GITHUB_URL
cd course-registration-backend
```

### 2. Create a Database

```sql
CREATE DATABASE course_registration;
```

### 3. Configure Database Connection

Update the `application.properties` file.

```properties
spring.application.name=Course_Regestration_System_Application

server.port=${PORT:8080}

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Set the database environment variables in your IDE or terminal.

| Variable | Example |
|----------|---------|
| DB_URL | jdbc:mysql://localhost:3306/course_registration |
| DB_USERNAME | root |
| DB_PASSWORD | Your database password |
| FRONTEND_URL | http://localhost:5173 |

Never commit database credentials to GitHub.

### 4. Run the Application

**Windows**

```bash
.\mvnw.cmd spring-boot:run
```

**Linux / macOS**

```bash
./mvnw spring-boot:run
```

### 5. Test the API

Open the following URL:

```text
http://localhost:8080/courses
```

## Deployment

<div align="center">

![Vercel](https://img.shields.io/badge/Frontend-Vercel-000000?style=for-the-badge&logo=vercel)
![Render](https://img.shields.io/badge/Backend-Render-46E3B7?style=for-the-badge&logo=render&logoColor=black)
![Aiven](https://img.shields.io/badge/Database-Aiven-FF355E?style=for-the-badge&logo=mysql&logoColor=white)

</div>

```mermaid
flowchart LR
    A[React - Vercel] <-->|HTTPS| B[Spring Boot - Render]
    B <-->|JDBC| C[(MySQL - Aiven)]
```

| Component | Platform |
|-----------|----------|
| Frontend | Vercel |
| Backend | Render |
| Database | Aiven |
| Containerization | Docker |
| Version Control | GitHub |

## What I Learned

Through this project, I gained practical experience in:

- Developing REST APIs with Spring Boot
- Working with Spring Data JPA and Hibernate
- Connecting Java applications to MySQL
- Implementing layered architecture
- Integrating React with Spring Boot
- Managing environment variables
- Preparing applications for cloud deployment

## Project Roadmap

- [x] Spring Boot backend development
- [x] MySQL database integration
- [x] Course registration API
- [x] Enrolled students API
- [x] React frontend integration
- [ ] Verify cloud deployment
- [ ] JWT authentication
- [ ] Admin dashboard
- [ ] Duplicate enrollment prevention
- [ ] Swagger API documentation
- [ ] Email notifications

## Security

This project is intended for learning and portfolio purposes.

The enrolled students endpoint requires authentication and authorization before being used with real student information.

---

## Author

<div align="center">

### Madhan M

Aspiring Full Stack Developer

Passionate about building full-stack web applications and improving my software development skills.

[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github)](https://github.com/MADHANNVP)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin)](https://www.linkedin.com/in/madhan2006/)

---
Developed by **Madhan M**

</div>
