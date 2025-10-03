# JobApp Spring Boot Project

A simple, vibrant CRUD web application for managing job posts, built with Spring Boot, Thymeleaf, Spring Data JPA, and H2 database.

## Features
- Add, view, edit, and delete job posts
- Modern, responsive UI with Thymeleaf templates
- In-memory H2 database for easy setup

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven (or use the included `mvnw` wrapper)

### Setup & Run
1. Clone or download this repository.
2. Open a terminal in the project root directory.
3. Run the app:
   ```bash
   ./mvnw spring-boot:run
   # or
   mvn spring-boot:run
   ```
4. Open your browser and go to [http://localhost:8080/](http://localhost:8080/)

### Project Structure
- `model/JobPost.java` - Entity representing a job post
- `repository/JobPostRepository.java` - JPA repository for CRUD operations
- `service/JobPostService.java` - Service layer for business logic
- `controller/JobPostController.java` - Handles web requests
- `templates/home.html` - Job list page
- `templates/addjob.html` - Add/edit job form
- `templates/success.html` - Confirmation page after saving a job
- `application.properties` - Database and app configuration

## Customization
- Update HTML/CSS in `templates/` for your own look and feel
- Switch to a persistent database by editing `application.properties`

## Troubleshooting
- If you see a Whitelabel Error Page, check your controller mappings and template names.
- For 500 errors, ensure your model has public getters/setters and your database is configured.

## License
This project is for learning and demonstration purposes.
