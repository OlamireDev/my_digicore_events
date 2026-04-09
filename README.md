# DigiCoreEvents

## 📌 Project description 
DigiCoreEvents is a Spring Boot REST API for managing events and event bookings. It provides endpoints to create and retrieve events, book seats for events, list bookings for a given event, and delete bookings.

## 🛠️ Technology stack
- Java 17
- Spring Boot 3.5.6
- Spring Web
- Spring Data JPA
- Spring Validation
- H2 in-memory database
- Lombok
- Springdoc OpenAPI / Swagger UI
- Maven
## ⚙️ Build Instructions

Using Maven Wrapper (recommended):

### Linux / Mac
```bash
./mvnw clean package
```
### Windows
```bash
mvnw.cmd clean package
```

## ▶️ Run the Application
### Linux / Mac
```bash
./mvnw spring-boot:run
```

### Windows
```bash
mvnw.cmd spring-boot:run
```

The application will start on:

http://localhost:8989

## 📚 API Documentation (Swagger)

### Swagger UI:

http://localhost:8989/swagger-ui/index.html


### OpenAPI JSON:

http://localhost:8989/v3/api-docs

## 🧩 Features
- Create and manage events
- Book seats for events
- Retrieve event details
- List bookings by event
- Delete bookings
- Request validation for API inputs
- Interactive API documentation via Swagger

## 🧠 Design Decisions & Assumptions
- Uses an H2 in-memory database, so data is not persisted after application
- API endpoints are versioned under: ```/api/v1```
- Validation is enforced using Spring Validation
- Swagger is integrated for easy API exploration and testing
- Built using Maven with Java 17 compatibility

## 🚀 Possible Improvements
- Add persistent database support (e.g., PostgreSQL or MySQL)
- Implement authentication and authorization (e.g., JWT)
- Add pagination and filtering for endpoints
- Improve error handling with standardized response models
- Add unit and integration tests