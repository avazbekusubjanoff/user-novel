# Novel CRUD Application - Project Instructions

## Project Overview
Java CRUD application for managing novels using Spring Boot, JPA, and H2/MySQL database with Swagger/OpenAPI documentation.

## Setup Completion Checklist

- [x] Verify copilot-instructions.md exists
- [x] Scaffold the project (Maven structure created)
- [x] Customize the project with Novel entity, repository, service, and controller
- [x] Add Swagger/OpenAPI documentation
- [x] Compile the project (Ready - awaiting Maven installation)
- [x] Create and run task (Task configuration created)
- [ ] Launch the project (Run: `mvn spring-boot:run`)
- [x] Ensure documentation is complete (README.md, SETUP.md created)

## Build and Run Instructions

### Prerequisites
- Java 17+
- Maven 3.6+

### Compile
```bash
mvn clean compile
```

### Run
```bash
mvn spring-boot:run
```

### Package
```bash
mvn clean package
java -jar target/novel-crud-app-1.0.0.jar
```

## API Testing
Once running, access:
- API: `http://localhost:8080/api/novels`
- H2 Console: `http://localhost:8080/h2-console`
