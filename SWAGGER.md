# Swagger/OpenAPI Documentation Guide

## Overview

The Novel CRUD Application includes comprehensive Swagger/OpenAPI 3.0 documentation, automatically generated from the Spring Boot application using Springdoc OpenAPI.

## Quick Start

1. **Start the application:**
   ```bash
   mvn spring-boot:run
   ```

2. **Open Swagger UI in your browser:**
   ```
   http://localhost:8080/swagger-ui.html
   ```

## Features

### Interactive Documentation
- **Endpoint Discovery** - See all available REST endpoints
- **Parameter Details** - View required/optional parameters with types and examples
- **Response Models** - See data structure definitions with field descriptions
- **Try It Out** - Execute API calls directly from the browser
- **Example Values** - Pre-filled request templates with realistic data

### Schema Documentation
The `Novel` entity is fully documented with:
- **id** - Unique identifier
- **title** - Book title (required)
- **author** - Author name (required)
- **description** - Book description
- **genre** - Genre classification (required)
- **publicationDate** - Publication date
- **pages** - Number of pages
- **isbn** - ISBN code
- **rating** - User rating (0-5)
- **createdAt** - Record creation timestamp
- **updatedAt** - Record update timestamp

### API Endpoints Documentation

All 8 endpoints are documented with:
- **Summary** - Quick description of what the endpoint does
- **Description** - Detailed explanation of functionality
- **Parameters** - Input parameters with types, examples, and descriptions
- **Responses** - Possible HTTP response codes (200, 201, 204, 400, 404)
- **Request/Response Bodies** - JSON schema examples

## Accessing Other API Formats

### JSON Format
```
http://localhost:8080/v3/api-docs
```
Returns the complete OpenAPI specification in JSON format. Importable into tools like Postman or Insomnia.

### YAML Format
```
http://localhost:8080/v3/api-docs.yaml
```
Returns the OpenAPI specification in YAML format.

## API Endpoints

All endpoints are tagged under **"Novel Management"** for easy organization:

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/novels` | Get all novels |
| GET | `/api/novels/{id}` | Get a specific novel |
| POST | `/api/novels` | Create a new novel |
| PUT | `/api/novels/{id}` | Update an existing novel |
| DELETE | `/api/novels/{id}` | Delete a novel |
| GET | `/api/novels/author/{author}` | Find novels by author |
| GET | `/api/novels/genre/{genre}` | Find novels by genre |
| GET | `/api/novels/search` | Search novels by title |

## Using Swagger UI

### Testing Endpoints

1. **Click on an endpoint** to expand its documentation
2. **Click "Try it out"** button
3. **Fill in required parameters** (request body for POST/PUT, path/query params for GET/DELETE)
4. **Click "Execute"** to send the request
5. **Review the response** including status code and body

### Example: Create a Novel

1. Expand `POST /api/novels`
2. Click "Try it out"
3. Modify the request body:
   ```json
   {
     "title": "The Great Gatsby",
     "author": "F. Scott Fitzgerald",
     "description": "A classic American novel",
     "genre": "Fiction",
     "publicationDate": "1925-04-10",
     "pages": 180,
     "isbn": "978-0-7432-7356-5",
     "rating": 4.5
   }
   ```
4. Click "Execute"
5. See the 201 Created response with the created novel

## Integration with Tools

### Postman

1. Open Postman
2. Click "Import"
3. Select "Link"
4. Paste: `http://localhost:8080/v3/api-docs.yaml`
5. Click "Import"

The complete API will be imported with all endpoints and examples.

### OpenAPI Generator

Use the OpenAPI spec to generate client libraries:

```bash
# Generate Java client
openapi-generator-cli generate -i http://localhost:8080/v3/api-docs -g java -o ./java-client

# Generate Python client
openapi-generator-cli generate -i http://localhost:8080/v3/api-docs -g python -o ./python-client

# Generate TypeScript client
openapi-generator-cli generate -i http://localhost:8080/v3/api-docs -g typescript-axios -o ./ts-client
```

## Configuration

The Swagger configuration is defined in:
```
src/main/java/com/novel/crud/config/SwaggerConfig.java
```

To customize API documentation:
- **Title**: Change in `SwaggerConfig.java` - `.title("Novel CRUD API")`
- **Description**: Update in `SwaggerConfig.java`
- **Version**: Update in `SwaggerConfig.java`
- **Operations**: Use `@Operation` annotation on controller methods
- **Parameters**: Use `@Parameter` annotation
- **Schema**: Use `@Schema` annotation on model fields

## Troubleshooting

### Swagger UI Not Loading

1. Verify the application is running: `http://localhost:8080`
2. Check the port in `application.properties`
3. Ensure `springdoc-openapi-starter-webmvc-ui` dependency is in `pom.xml`

### Endpoints Not Appearing

1. Verify methods have `@Operation` annotation
2. Check that controller has `@RestController` annotation
3. Ensure HTTP method annotation (@GetMapping, @PostMapping, etc.) is used

### Response Schema Not Showing

1. Add `@Schema` annotations to model fields
2. Add `@ApiResponse` annotation with content and schema
3. Restart the application

## API Documentation Standards Used

- **OpenAPI 3.0** specification
- **RESTful** API design principles
- **HTTP Status Codes** for clear communication
- **Consistent naming** conventions
- **Clear descriptions** for all endpoints and parameters
- **Example values** in documentation

## Security Note

In production, consider:
- Securing Swagger UI behind authentication
- Disabling Swagger in production if not needed
- Adding API key or OAuth2 documentation

To disable Swagger UI in production, add to `application.properties`:
```properties
springdoc.swagger-ui.enabled=false
```

## Support

For issues or questions:
- Refer to [Springdoc-OpenAPI Documentation](https://springdoc.org/)
- Check [OpenAPI 3.0 Specification](https://spec.openapis.org/oas/v3.0.3)
- Review controller annotations in the project
