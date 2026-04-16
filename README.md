# Novel CRUD Application

A Spring Boot REST API application for managing a collection of novels with full CRUD (Create, Read, Update, Delete) operations.

## Features

- **Create** new novels with details like title, author, genre, publication date, pages, ISBN, and rating
- **Read** all novels or search by ID, author, genre, or title
- **Update** existing novel information
- **Delete** novels from the database
- RESTful API endpoints with proper HTTP status codes
- **Swagger/OpenAPI Documentation** - Interactive API documentation with Swagger UI
- H2 in-memory database for development
- MySQL support for production
- Auto-timestamp tracking (created_at, updated_at)

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Hibernate ORM**
- **Springdoc OpenAPI 2.1.0** (Swagger/OpenAPI 3.0)
- **H2 Database** (development)
- **MySQL** (production)
- **Maven**
- **Lombok**

## Project Structure

```
novel-crud-app/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/novel/crud/
│   │   │       ├── config/
│   │   │       │   └── SwaggerConfig.java
│   │   │       ├── model/
│   │   │       │   └── Novel.java
│   │   │       ├── repository/
│   │   │       │   └── NovelRepository.java
│   │   │       ├── service/
│   │   │       │   └── NovelService.java
│   │   │       ├── controller/
│   │   │       │   └── NovelController.java
│   │   │       └── NovelCrudApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Installation

1. Clone or navigate to the project directory
2. Install dependencies:
   ```bash
   mvn clean install
   ```

### Running the Application

Start the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Swagger/OpenAPI Documentation

Once the application is running, access the interactive API documentation:

- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON**: `http://localhost:8080/v3/api-docs`
- **OpenAPI YAML**: `http://localhost:8080/v3/api-docs.yaml`

The Swagger UI provides an interactive interface to:
- View all available endpoints
- See detailed parameter and response information
- Try out API requests directly from the browser
- View request/response examples

## API Endpoints

### Novels

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/novels` | Get all novels |
| GET | `/api/novels/{id}` | Get novel by ID |
| POST | `/api/novels` | Create a new novel |
| PUT | `/api/novels/{id}` | Update a novel |
| DELETE | `/api/novels/{id}` | Delete a novel |
| GET | `/api/novels/author/{author}` | Find novels by author |
| GET | `/api/novels/genre/{genre}` | Find novels by genre |
| GET | `/api/novels/search?title={title}` | Search novels by title |

## Example Requests

### Create a Novel
```bash
curl -X POST http://localhost:8080/api/novels \
  -H "Content-Type: application/json" \
  -d '{
    "title": "The Great Gatsby",
    "author": "F. Scott Fitzgerald",
    "description": "A classic American novel",
    "genre": "Fiction",
    "publicationDate": "1925-04-10",
    "pages": 180,
    "isbn": "978-0-7432-7356-5",
    "rating": 4.5
  }'
```

### Get All Novels
```bash
curl http://localhost:8080/api/novels
```

### Update a Novel
```bash
curl -X PUT http://localhost:8080/api/novels/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "The Great Gatsby",
    "author": "F. Scott Fitzgerald",
    "description": "Updated description",
    "genre": "Fiction",
    "publicationDate": "1925-04-10",
    "pages": 180,
    "isbn": "978-0-7432-7356-5",
    "rating": 4.8
  }'
```

### Delete a Novel
```bash
curl -X DELETE http://localhost:8080/api/novels/1
```

## Database Configuration

### Development (H2)
The application uses H2 in-memory database by default. Access the H2 console at:
```
http://localhost:8080/h2-console
```

### Production (MySQL)
To use MySQL, update `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/noveldb
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update
```

## API Documentation

### Swagger UI Features

Once the application is running, visit `http://localhost:8080/swagger-ui.html` to access the interactive API documentation. The Swagger UI provides:

- **Endpoint Discovery** - View all available API endpoints with their HTTP methods
- **Parameter Documentation** - See required and optional parameters for each endpoint
- **Schema Definitions** - Review data model definitions with examples
- **Try It Out** - Execute API requests directly from the browser without using curl or Postman
- **Response Examples** - See example request/response payloads
- **Status Codes** - Understand different HTTP response codes and their meanings

### OpenAPI Specifications

Access machine-readable API specifications at:
- JSON format: `http://localhost:8080/v3/api-docs`
- YAML format: `http://localhost:8080/v3/api-docs.yaml`

These can be imported into tools like Postman for further testing and integration.

## Testing

Run tests with:
```bash
mvn test
```

## Build and Package

Create a JAR file:
```bash
mvn clean package
```

Run the JAR:
```bash
java -jar target/novel-crud-app-1.0.0.jar
```

## License

This project is open source and available under the MIT License.
