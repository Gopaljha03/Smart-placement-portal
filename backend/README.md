# Smart Placement Portal - Spring Boot Backend

A comprehensive Spring Boot 3 application for managing college placements with role-based authentication (Student, Recruiter, Admin).

## Features

- **User Management**: Three roles - Student, Recruiter, Admin
- **JWT Authentication**: Secure login with token-based authentication
- **Job Management**: Recruiters can post and manage job listings
- **Smart Eligibility Engine**: Automatic matching of students to jobs based on CGPA and skills
- **Resume Management**: PDF resume upload and text extraction
- **Application Tracking**: Students can apply for jobs, recruiters can track applications

## Prerequisites

- Java 17+
- Maven 3.8+
- PostgreSQL 12+ (or use H2 for development)
- Git

## Project Structure

```
backend/
├── pom.xml
└── src/main/
    ├── java/com/placement/portal/
    │   ├── PlacementPortalApplication.java
    │   ├── config/              # Spring configuration
    │   ├── security/            # JWT & authentication
    │   ├── controller/          # REST endpoints
    │   ├── service/             # Business logic
    │   ├── repository/          # Database queries
    │   ├── entity/              # JPA entities
    │   ├── dto/                 # Data transfer objects
    │   ├── exception/           # Exception handling
    │   └── util/                # Utility classes
    └── resources/
        ├── application.properties
        └── static/uploads/      # Resume files
```

## Getting Started

### 1. Clone and Setup

```bash
cd backend
mvn clean install
```

### 2. Configure Database

Edit `src/main/resources/application.properties`:

```properties
# PostgreSQL
spring.datasource.url=jdbc:postgresql://localhost:5432/placement_portal
spring.datasource.username=postgres
spring.datasource.password=your_password

# Or use H2 (development only)
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driver-class-name=org.h2.Driver
```

### 3. Update JWT Secret

In `application.properties`, change the JWT secret:

```properties
jwt.secret=your-strong-secret-key-at-least-32-characters-long
jwt.expiration=86400000  # 24 hours in milliseconds
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

Server runs on `http://localhost:8080/api`

## API Endpoints

### Authentication

- `POST /api/auth/login` - Login user
- `POST /api/auth/register/student` - Register student
- `POST /api/auth/register/recruiter` - Register recruiter

### Students

- `GET /api/students/profile` - Get current student profile
- `PUT /api/students/profile` - Update student profile
- `GET /api/students/{id}` - Get student by ID
- `GET /api/students` - Get all students
- `GET /api/students/branch/{branch}` - Get students by branch

### Jobs

- `GET /api/jobs` - Get all jobs
- `GET /api/jobs/{id}` - Get job by ID
- `POST /api/jobs` - Create new job (recruiter only)
- `PUT /api/jobs/{id}` - Update job (recruiter only)
- `DELETE /api/jobs/{id}` - Delete job (recruiter only)
- `GET /api/jobs/recruiter/my-jobs` - Get recruiter's jobs

### Applications

- Endpoints to be implemented

### Admin

- `GET /api/admin/dashboard` - Admin dashboard (admin only)

## Key Technologies

- **Spring Boot 3.2**: Main framework
- **Spring Security**: Authentication & authorization
- **JWT**: Token-based security
- **Spring Data JPA**: Database abstraction
- **Hibernate**: ORM
- **PostgreSQL**: Primary database
- **Lombok**: Boilerplate reduction
- **ModelMapper**: DTO mapping
- **Apache PDFBox**: PDF text extraction
- **Apache Tika**: File parsing

## Next Steps

### 1. Implement Remaining Controllers
- `ApplicationController` - Job applications
- `RecruiterController` - Recruiter management
- `AdminController` - Admin functions

### 2. Add Resume Upload Endpoint
In `StudentController`:
```java
@PostMapping("/resume/upload")
public ResponseEntity<?> uploadResume(@RequestParam MultipartFile file, Authentication auth) {
    // Implementation
}
```

### 3. Implement Eligibility Matching
Complete the matching logic in `EligibilityServiceImpl` and `ResumeAnalysisServiceImpl`

### 4. Add Pagination & Search
```java
// In repositories
Page<Job> findByCompanyNameContainingIgnoreCase(String name, Pageable pageable);
```

### 5. Testing
Create unit tests in `src/test/java/`:
```bash
mvn test
```

## Common Issues & Solutions

### Port Already in Use
```bash
# Change port in application.properties
server.port=8081
```

### Database Connection Error
Ensure PostgreSQL is running and credentials are correct in `application.properties`

### JWT Token Invalid
- Check JWT secret matches between generation and validation
- Verify token hasn't expired (default 24 hours)
- Include `Authorization: Bearer <token>` header in requests

## Learning Resources

- [Spring Boot Official Docs](https://spring.io/projects/spring-boot)
- [Spring Security + JWT](https://www.youtube.com/c/Telusko)
- [REST API Best Practices](https://www.youtube.com/c/JavaTechie)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)

## Build & Deployment

### Build WAR for Production
```bash
mvn clean package
```

### Docker Build (Optional)
Create `Dockerfile` in backend/:
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/smart-placement-portal-1.0.0.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

```bash
docker build -t placement-portal .
docker run -p 8080:8080 placement-portal
```

## License

MIT License - feel free to use for educational purposes

## Support

For issues or questions:
1. Check existing issues
2. Create a new issue with detailed description
3. Include error logs and steps to reproduce
