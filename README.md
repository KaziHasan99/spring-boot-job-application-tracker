# Spring Boot Job Application Tracker

A RESTful backend application built using Java and Spring Boot that allows users to securely manage and track their job applications.

The application implements JWT authentication, user-specific authorization, PostgreSQL persistence, and a layered architecture.

## Technologies Used

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- PostgreSQL
- JWT (JSON Web Token)
- BCrypt
- Maven
- JUnit 5
- Mockito
- Postman
- Docker
- Render
- Git and GitHub

## Features

- User registration and login
- JWT-based authentication
- Secure password hashing using BCrypt
- User-specific access to job applications
- Create, retrieve, update, and delete job applications
- Search applications by company or position
- Pagination and sorting
- Request validation
- Global exception handling
- Relational database persistence
- CORS configuration
- Development and production profiles
- Environment-based configuration
- Automated deployment through GitHub and Render

## Application Architecture

The application follows a layered architecture:

Client → Controller → Service → Repository → Database

- Controller: Handles HTTP requests and responses.
- Service: Contains business logic.
- Repository: Handles database operations.
- Model: Defines database entities.
- DTO: Defines request and response objects.
- Exception: Handles application errors.
- Security: Handles authentication and authorization.

## Database Design

The application uses PostgreSQL with two main entities:

### User

- ID
- Name
- Email
- Password (hashed)

### Job Application

- ID
- Company
- Position
- User ID (foreign key)

A one-to-many relationship exists between users and job applications. Each user can own multiple job applications, while each application belongs to one user.

## API Endpoints

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | /users | Register a new user |
| POST | /login | Authenticate and receive a JWT |

### Job Applications

| Method | Endpoint | Description |
|---|---|---|
| GET | /applications | Retrieve user's applications |
| GET | /applications/{id} | Retrieve an application by ID |
| POST | /applications | Create a job application |
| PUT | /applications/{id} | Update a job application |
| DELETE | /applications/{id} | Delete a job application |

Job application endpoints require a valid JWT in the Authorization header.

## Security

- JWT-based stateless authentication
- BCrypt password hashing
- Token expiration after one hour
- User-specific resource authorization
- Input validation
- Configurable CORS policies
- Sensitive credentials supplied through environment variables
- HTTPS for the deployed application

## Running the Project Locally

### Prerequisites

- Java 21
- PostgreSQL
- Git
- IntelliJ IDEA (recommended)
- Postman (optional)

### Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/KaziHasan99/spring-boot-job-application-tracker.git
   ```

2. Open the project in IntelliJ IDEA.
3. Create a PostgreSQL database named `jobtracker`.
4. Configure the required environment variables.
5. Run `JobtrackerApplication.java`.

The local API is available at:

http://localhost:8080

## Environment Variables

| Variable | Purpose |
|---|---|
| DB_PASSWORD | PostgreSQL database password |
| JWT_SECRET | Base64-encoded JWT signing secret |
| DB_URL | Production JDBC database URL |
| DB_USERNAME | Production database username |
| FRONTEND_URL | Allowed production frontend origin |
| SPRING_PROFILES_ACTIVE | Active Spring Boot profile |

For local development, configure DB_PASSWORD and JWT_SECRET.

The JWT secret must decode to at least 32 bytes.

The development profile uses a local PostgreSQL database.
The production profile uses environment-based database configuration and schema validation.

Never commit database passwords or JWT secrets to version control.

## Testing

The application includes automated tests using JUnit and Mockito.

Test coverage includes:

- Model behavior
- User registration
- Duplicate email handling
- Job application service operations
- Controller responses
- Resource-not-found scenarios

Eight targeted automated tests have passed.

Additional manual API testing was performed using Postman, including authentication, CRUD operations, and user-specific authorization.

## Deployment

The backend is deployed on Render using Docker and a hosted PostgreSQL database.

Live API:

https://spring-boot-job-application-tracker-8tkr.onrender.com

The application supports automatic redeployment when changes are pushed to the master branch.

Note: The free hosting instance may take additional time to respond after inactivity. The free database also has a limited lifetime.

A new production database requires schema initialization before starting the application with schema validation enabled.

## Future Improvements

- React frontend
- Full-stack integration
- Swagger/OpenAPI documentation
- Flyway database migrations
- Refresh token support
- API rate limiting
- Additional integration tests
- Automated testing pipeline
- Application monitoring

## Author

Kazi Hasan

GitHub: https://github.com/KaziHasan99