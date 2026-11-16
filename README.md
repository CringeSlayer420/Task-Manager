# Task Manager — REST API

A REST API for managing tasks, built with Java and Spring Boot. Tasks are stored in PostgreSQL, which runs in Docker.

Frontend: [Task-Manager-Frontend](https://github.com/FleepTech/Task-Manager-Frontend) (TypeScript)

## Features

- Create, update, delete and list tasks
- Mark tasks as completed (toggle)
- Each task has a title, due date and priority (`LOW`, `MEDIUM`, `HIGH`)
- Input validation: title required, due date can't be in the past, priority required
- Global error handling with consistent JSON error responses (`400`, `404`, `500`)
- CORS configured for the frontend running on `http://localhost:5173`

## Tech stack

Java 26 · Spring Boot 4 · Spring Data JPA (Hibernate) · Bean Validation · PostgreSQL 17 · Docker Compose · Maven

## Getting started

Requirements: JDK 26, Maven, Docker.

```bash
git clone https://github.com/FleepTech/Task-Manager.git
cd Task-Manager

# start the database
docker compose up -d

# run the API
mvn spring-boot:run
```

The API runs at `http://localhost:8080`. Tables are created automatically on first run.

## Endpoints

| Method | Path | Description |
| --- | --- | --- |
| GET | `/tasks` | List all tasks |
| POST | `/tasks` | Create a task |
| PATCH | `/tasks/{taskId}` | Update a task's title, due date or priority |
| PATCH | `/tasks/{taskId}/toggle` | Toggle a task's completed status |
| DELETE | `/tasks/{taskId}` | Delete a task |

Create a task:

```bash
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"title": "Write README", "dueDate": "2026-12-01", "priority": "HIGH"}'
```

Response (`201 Created`):

```json
{
  "taskId": 1,
  "title": "Write README",
  "dueDate": "2026-12-01",
  "priority": "HIGH",
  "completed": false
}
```

Error example (`404 Not Found`):

```json
{
  "status": 404,
  "message": "Task with id 42 not found."
}
```

## Project structure

```
src/main/java/com/fleep/taskmanager/
├── controller/   # REST endpoints
├── service/      # business logic
├── repository/   # database access (Spring Data JPA)
├── model/        # Task entity, Priority enum
├── dto/          # request objects with validation
├── exception/    # custom exceptions and global error handler
└── config/       # CORS configuration
```

## Roadmap

- [ ] Unit and integration tests (JUnit 5, Mockito)
- [ ] Authentication (Spring Security + JWT)
- [ ] API documentation (Swagger / OpenAPI)
- [ ] Dockerfile for the API itself
