# TaskBoard

TaskBoard is a personal task and label management REST API built with Spring Boot.

TaskBoard is a personal productivity backend where users can create tasks, assign labels, set deadlines, track task status, and search their own tasks.

The project focuses on clean CRUD design, ownership-based authorization, filtering, sorting, pagination, transactional service-layer logic, and maintainable backend architecture following modern Spring Boot development practices.

---

## Project Background

This project was developed as part of a backend training program.

The objective was to design and implement a personal productivity management system where authenticated users can manage their own tasks and labels while applying modern backend development practices.

The project demonstrates practical Spring Boot concepts including JWT authentication, user ownership validation, DTO-based architecture, entity relationships, dynamic searching with specifications, database migrations, and clean service-layer design.

---

## Features

### Authentication

- User registration
- User login
- JWT access token authentication
- Stateless authentication using Spring Security

### Task Management

- Create tasks
- Update tasks
- Delete tasks with soft delete support
- Retrieve personal tasks
- Retrieve task details by id
- Assign multiple labels to tasks
- Set task deadlines
- Track task status:
    - TODO
    - IN_PROGRESS
    - BLOCKED
    - DONE

### Label Management

- Create labels
- Update labels
- Delete labels with soft delete support
- Retrieve personal labels
- Attach multiple labels to tasks

### Task Search and Filtering

- Filter tasks by status
- Filter tasks by label
- Filter tasks by deadline range
- Search tasks by keyword
- Sort tasks
- Paginate task results

### Additional Features

- Export completed tasks as CSV
- Task reminders using Spring Scheduler
- Dynamic task search using Specification API

### Security

- JWT-based authentication
- BCrypt password hashing
- User ownership validation
- Protected API endpoints
- Stateless security configuration
- Global exception handling
- Request validation using Jakarta Validation

### Developer Experience

- Interactive API documentation with Swagger / OpenAPI
- DTO-based request and response models
- Entity-to-DTO mapping using MapStruct
- Clean layered architecture
- Database migrations using Flyway

---

## Security Highlights

- JWT authentication with Spring Security
- Stateless authentication
- BCrypt password encryption
- Ownership-based authorization
- Users can only access their own tasks and labels
- Protected CRUD operations
- Centralized exception handling
- Secure request validation

---

## Technology Stack

- Java 21
- Spring Boot 3
- Spring Security 6
- Spring Data JPA
- PostgreSQL
- Flyway
- JWT (JJWT)
- MapStruct
- Lombok
- Jakarta Validation
- Spring Scheduler
- SpringDoc OpenAPI (Swagger)
- Gradle

---

## Task Management Flow

```text
Register
    │
    ▼
Login
    │
    ▼
JWT Access Token
    │
    ▼
Create Tasks
    │
    ▼
Assign Labels
    │
    ▼
Filter / Search / Manage Tasks
    │
    ▼
Export Completed Tasks
```

---

## API Endpoints

### Authentication

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/v1/auth/register` | Register a new user |
| POST | `/api/v1/auth/login` | Authenticate a user |

---

### Labels

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/v1/labels` | Create a new label |
| GET | `/api/v1/labels` | Retrieve all user's labels |
| GET | `/api/v1/labels/{id}` | Retrieve label by id |
| PUT | `/api/v1/labels/{id}` | Update a label |
| DELETE | `/api/v1/labels/{id}` | Soft delete a label |

---

### Tasks

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/v1/tasks` | Create a new task |
| GET | `/api/v1/tasks` | Retrieve filtered and paginated tasks |
| GET | `/api/v1/tasks/{id}` | Retrieve task by id |
| PUT | `/api/v1/tasks/{id}` | Update a task |
| DELETE | `/api/v1/tasks/{id}` | Soft delete a task |
| GET | `/api/v1/tasks/export` | Export completed tasks as CSV |

---

## Running the Project

### Prerequisites

Make sure the following tools are installed:

- Java 21
- Docker & Docker Compose
- Git

---

## Clone the Repository

```bash
git clone https://github.com/yourusername/taskboard.git
```

---

## Navigate to the Project

```bash
cd taskboard
```

---

## Configure Environment Variables

Create environment variables or configure them in your IDE:

```env
POSTGRES_DB=taskboard_db
POSTGRES_USER=postgres
POSTGRES_PASSWORD=your_password

JWT_SECRET=your_jwt_secret

JWT_EXPIRATION=900000
```

> **Important**
>
> Spring Boot does **not** automatically load `.env` files when the application is started from IntelliJ IDEA.
>
> If you run the project from IntelliJ:
>
> - Open **Run → Edit Configurations**
> - Select your Spring Boot configuration
> - Add the required environment variables
>
> Alternatively, you can use the **EnvFile** IntelliJ plugin.

---

## Start PostgreSQL

Start PostgreSQL using Docker Compose:

```bash
docker compose up -d
```

---

## Run the Application

**Linux / macOS**

```bash
./gradlew bootRun
```

**Windows**

```bash
gradlew.bat bootRun
```

---

## Swagger Documentation

Once the application is running, the API documentation is available at:

```text
http://localhost:8080/swagger-ui/index.html
```

---