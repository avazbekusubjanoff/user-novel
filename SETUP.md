# Novel CRUD Application - Setup Guide

## Quick Start

Your **Novel CRUD Java Application** has been successfully created! Follow these steps to get started.

## Prerequisites

- **Java 17+** (You have: OpenJDK 25.0.2 ✓)
- **Maven 3.6+** (Need to install)
- **Git** (Optional, for version control)

## Step 1: Install Maven

### On Linux (Ubuntu/Debian)
```bash
sudo apt-get update
sudo apt-get install -y maven
```

### On macOS
```bash
brew install maven
```

### On Windows
Download from https://maven.apache.org/download.cgi and add to PATH

### Verify Installation
```bash
mvn -version
```

## Step 2: Build the Project

Navigate to the project directory and run:

```bash
cd /home/U2410263/Desktop/user-novel
mvn clean package
```

This will:
- Download dependencies
- Compile the source code
- Run tests
- Create a JAR file: `target/novel-crud-app-1.0.0.jar`

## Step 3: Run the Application

### Option 1: Using Maven
```bash
mvn spring-boot:run
```

### Option 2: Using Java JAR
```bash
java -jar target/novel-crud-app-1.0.0.jar
```

The application will start on `http://localhost:8080`

## Step 4: Test the API

### Using Swagger UI (Recommended)
Open your browser and navigate to:
```
http://localhost:8080/swagger-ui.html
```

This provides an interactive interface where you can:
- View all API endpoints
- See endpoint descriptions and parameter information
- Try out API requests directly from the browser
- View request/response examples

### Using cURL

#### Get All Novels
```bash
curl http://localhost:8080/api/novels
```

#### Create a Novel
```bash
curl -X POST http://localhost:8080/api/novels \
  -H "Content-Type: application/json" \
  -d '{
    "title": "1984",
    "author": "George Orwell",
    "description": "A dystopian novel",
    "genre": "Science Fiction",
    "publicationDate": "1949-06-08",
    "pages": 328,
    "isbn": "978-0451524935",
    "rating": 4.7
  }'
```

### View H2 Database Console
Open browser: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:noveldb`
- Username: `sa`
- Password: (leave blank)

## Project Structure

```
user-novel/
├── src/main/java/com/novel/crud/
│   ├── NovelCrudApplication.java      # Entry point
│   ├── model/
│   │   └── Novel.java                 # Entity class
│   ├── repository/
│   │   └── NovelRepository.java        # Database access
│   ├── service/
│   │   └── NovelService.java           # Business logic
│   └── controller/
│       └── NovelController.java        # REST endpoints
├── src/main/resources/
│   └── application.properties          # Configuration
├── pom.xml                              # Maven dependencies
├── README.md                            # Full documentation
└── build.sh / build.bat                # Build scripts
```

## Available API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/novels` | Get all novels |
| GET | `/api/novels/{id}` | Get novel by ID |
| POST | `/api/novels` | Create a new novel |
| PUT | `/api/novels/{id}` | Update a novel |
| DELETE | `/api/novels/{id}` | Delete a novel |
| GET | `/api/novels/author/{author}` | Find by author |
| GET | `/api/novels/genre/{genre}` | Find by genre |
| GET | `/api/novels/search?title={title}` | Search by title |

## Features

✓ Complete CRUD operations for novels
✓ REST API with proper HTTP status codes
✓ Spring Boot auto-configuration
✓ JPA/Hibernate ORM support
✓ **Swagger/OpenAPI documentation** with interactive UI
✓ H2 in-memory database (dev)
✓ MySQL support (production)
✓ Automatic timestamp tracking
✓ Search and filter capabilities
✓ Lombok annotations for clean code

## Documentation and Tools

Once the application is running, access the following resources:

| Resource | URL | Purpose |
|----------|-----|---------|
| Swagger UI | `http://localhost:8080/swagger-ui.html` | Interactive API documentation |
| OpenAPI JSON | `http://localhost:8080/v3/api-docs` | Machine-readable API spec |
| OpenAPI YAML | `http://localhost:8080/v3/api-docs.yaml` | YAML format API spec |
| H2 Console | `http://localhost:8080/h2-console` | Database management tool |

## Production Setup

To use MySQL instead of H2:

1. Update `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/noveldb
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=validate
```

2. Create the database:
```sql
CREATE DATABASE noveldb;
```

## Troubleshooting

**Maven command not found:**
- Ensure Maven is installed: `mvn -version`
- Add Maven bin directory to PATH environment variable

**Port 8080 already in use:**
- Change port in `application.properties`: `server.port=8081`

**H2 Console not accessible:**
- Verify it's enabled: `spring.h2.console.enabled=true`

**Tests failing:**
- Run: `mvn test` to see detailed error messages

## IDEs

This project works with:
- IntelliJ IDEA
- Eclipse
- VS Code (with Maven extension)
- NetBeans

## Next Steps

1. Install Maven
2. Run `mvn clean package`
3. Execute `java -jar target/novel-crud-app-1.0.0.jar`
4. Test the API at `http://localhost:8080/api/novels`

Happy coding! 📚🚀
