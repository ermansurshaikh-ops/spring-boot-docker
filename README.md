# Spring Boot Application with Docker

A containerized Spring Boot REST API integrated with PostgreSQL, using Docker and Docker Compose for application deployment and database management.

## Tech Stack

- Java 23
- Spring Boot
- Spring Data JPA / Hibernate
- PostgreSQL 16
- Docker
- Docker Compose
- Maven

## Project Features

- Employee CRUD REST APIs
- Spring Boot application containerization using Dockerfile
- PostgreSQL running in a separate Docker container
- Multi-container management using Docker Compose
- Container-to-container communication through Docker networking
- Named volumes for persistent database storage
- Environment variables for database configuration

## Project Architecture

```text
          Client
            |
            v
     Spring Boot API
       (Port 8080)
            |
            v
       PostgreSQL
       (Port 5432)
            |
            v
       Named Volume
```

Both application and database run as separate containers managed by Docker Compose.

## Project Structure

```text
spring-boot-docker/
├── src/
├── Dockerfile
├── docker-compose.yml
├── .dockerignore
├── .gitignore
├── .env.example
├── pom.xml
└── README.md
```

## Prerequisites

- Java 23 or compatible JDK
- Maven
- Docker Desktop
- Git

## Environment Configuration

Create a `.env` file in the project root:

```env
DB_USERNAME=your_username
DB_PASSWORD=your_password
```

Make sure `.env` is excluded from Git. Use `.env.example` to document the required variables without exposing credentials.

## Run the Application

Build and start the application and database:

```bash
docker compose up --build -d
```

Check running containers:

```bash
docker compose ps
```

View application logs:

```bash
docker compose logs -f app
```

Stop containers:

```bash
docker compose down
```

Stop containers without deleting persistent database data.

## API Endpoints

Base URL: `http://localhost:8081`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| POST | `/api/employees` | Create employee |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

## Database Persistence

PostgreSQL data is stored using a Docker named volume.

This ensures database data persists even when containers are stopped or recreated.

## Learning Outcomes

- Understanding Docker images and containers
- Writing Dockerfiles for Spring Boot applications
- Managing multiple services using Docker Compose
- Understanding Docker networking and service discovery
- Configuring environment variables
- Managing persistent data using Docker volumes

## Future Improvements

- Multi-stage Docker builds
- Health checks and startup dependencies
- Production-ready configuration
- CI/CD integration using GitHub Actions
