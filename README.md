# Spring Boot Task Manager

A beginner-friendly Java 21 / Spring Boot REST API for practicing GitHub and cloud deployment.

## Requirements
- JDK 21
- Maven 3.9+ (or IntelliJ IDEA's bundled Maven)
- IntelliJ IDEA
- Postman or curl (optional)

## Run locally
Open this folder in IntelliJ as a Maven project, wait for dependencies to download, then run `TaskManagerApplication`.

Alternatively:
```bash
mvn spring-boot:run
```

The application runs on `http://localhost:8080` by default.

## API examples

### Get all tasks
```bash
curl http://localhost:8080/api/tasks
```

### Create a task
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Practice deployment","description":"Deploy to Render","completed":false}'
```

### Get task by ID
```bash
curl http://localhost:8080/api/tasks/1
```

### Update a task
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Spring Boot","description":"Practice REST APIs","completed":true}'
```

### Delete a task
```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

### Health check
```bash
curl http://localhost:8080/actuator/health
```

## Deploy on Render
1. Push this project to a GitHub repository.
2. In Render, choose **New > Web Service** and connect that repository.
3. Select **Docker** as the runtime.
4. Choose the free instance if it is offered for your account/region.
5. Deploy. The Dockerfile builds and starts the application.
6. Test `https://YOUR-SERVICE.onrender.com/actuator/health`.

## Important learning note
This sample stores tasks in memory using a `ConcurrentHashMap`. Data is reset whenever the application restarts or redeploys, and it is not shared across multiple instances. This is intentional for a first deployment exercise. Add PostgreSQL later to learn persistent cloud storage.
