# User Service - Spring Boot Application

A RESTful Spring Boot service for managing users with PostgreSQL database integration.

## Features

- User entity with fields: id, name, is_active, department
- RESTful API endpoints for CRUD operations
- PostgreSQL database integration
- Comprehensive test cases for database and API operations

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker (for containerized deployment)

## Running the Application

### Option 1: Using Docker Compose (Recommended)

This will start both PostgreSQL and the Spring Boot application in containers:

```bash
docker-compose up -d
```

The PostgreSQL database will be available at `localhost:5432` and the application at `http://localhost:8080`

To stop the containers:
```bash
docker-compose down
```

### Option 2: Using Maven with Docker PostgreSQL

This will start PostgreSQL in a Docker container and run the Spring Boot app locally:

1. Start PostgreSQL using Maven:
```bash
mvn docker:start
```

2. Run the application:
```bash
mvn spring-boot:run
```

3. Stop PostgreSQL:
```bash
mvn docker:stop
```

### Option 3: Manual PostgreSQL Setup

1. Install PostgreSQL and create a database:
```sql
CREATE DATABASE userdb;
```

2. Update database credentials in `src/main/resources/application.properties` if needed:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/userdb
spring.datasource.username=postgres
spring.datasource.password=postgres
```

3. Build and run:
```bash
mvn clean install
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Create User
```
POST /api/users
Content-Type: application/json

{
  "name": "John Doe",
  "isActive": true,
  "department": "Engineering"
}
```

### Get All Users
```
GET /api/users
```

### Get User by ID
```
GET /api/users/{id}
```

### Get Users by Department
```
GET /api/users/department/{department}
```

### Get Active Users
```
GET /api/users/active
```

### Update User
```
PUT /api/users/{id}
Content-Type: application/json

{
  "name": "Jane Doe",
  "isActive": false,
  "department": "Marketing"
}
```

### Delete User
```
DELETE /api/users/{id}
```

## Running Tests

The project includes two types of tests:

1. **Database Tests** (`UserRepositoryTest`): Tests database insertion, retrieval, and queries
2. **API Tests** (`UserControllerTest`): Tests RESTful API endpoints

Run all tests:
```bash
mvn test
```

Run specific test class:
```bash
mvn test -Dtest=UserRepositoryTest
mvn test -Dtest=UserControllerTest
```

Tests use H2 in-memory database, so no PostgreSQL setup is required for testing.

## Docker Support

The project includes Docker support with the following files:

- **Dockerfile**: Multi-stage build for creating the Spring Boot application image
- **docker-compose.yml**: Orchestrates PostgreSQL and the application containers
- **.dockerignore**: Excludes unnecessary files from the Docker build context
- **pom.xml**: Includes fabric8 docker-maven-plugin for starting PostgreSQL via Maven

### Docker Commands

Build the application image:
```bash
docker build -t user-service:latest .
```

Run PostgreSQL only (accessible at localhost:5432):
```bash
docker run -d -p 5432:5432 \
  -e POSTGRES_DB=userdb \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  postgres:15-alpine
```

## Project Structure

```
src/
├── main/
│   ├── java/com/example/userservice/
│   │   ├── UserServiceApplication.java
│   │   ├── controller/
│   │   │   └── UserController.java
│   │   ├── entity/
│   │   │   └── User.java
│   │   ├── repository/
│   │   │   └── UserRepository.java
│   │   └── service/
│   │       └── UserService.java
│   └── resources/
│       └── application.properties
└── test/
    ├── java/com/example/userservice/
    │   ├── controller/
    │   │   └── UserControllerTest.java
    │   └── repository/
    │       └── UserRepositoryTest.java
    └── resources/
        └── application.properties
```

## Example Usage

Create a user:
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Alice Johnson","isActive":true,"department":"Engineering"}'
```

Get all users:
```bash
curl http://localhost:8080/api/users
```

Get user by ID:
```bash
curl http://localhost:8080/api/users/1
```
