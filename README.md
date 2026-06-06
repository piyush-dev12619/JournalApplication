# Journal Application

A Spring Boot-based REST API application for managing journal entries with user authentication, weather integration, and email notifications.

## 📋 Table of Contents

- [Features](#features)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Configuration](#configuration)
- [API Documentation](#api-documentation)
- [API Endpoints](#api-endpoints)
- [Running the Application](#running-the-application)
- [Testing](#testing)

---

## ✨ Features

- **User Authentication & Authorization**
  - User signup and login with JWT tokens
  - Role-based access control (ADMIN, USER)
  - Password encryption with Spring Security

- **Journal Entry Management**
  - Create, read, update, and delete journal entries
  - User-specific journal entries
  - Full-text search capability

- **Weather Integration**
  - Fetch real-time weather data by city
  - Temperature retrieval and caching

- **Email Notifications**
  - Scheduled email notifications
  - Kafka consumer integration for async processing

- **API Documentation**
  - Swagger UI (OpenAPI 3.0) integration
  - Interactive API documentation and testing

- **Caching & Performance**
  - Redis caching support
  - Optimized database queries

---

## 🛠️ Technologies Used

### Core Framework
- **Spring Boot** 3.5.12 (SNAPSHOT)
- **Spring Security** 6.5.9 with JWT authentication
- **Spring Data MongoDB** 4.5.10
- **Spring Kafka** 3.3.14

### Database & Cache
- **MongoDB** - NoSQL database for data persistence
- **Redis** - In-memory cache using Lettuce

### API & Documentation
- **SpringDoc OpenAPI** 2.3.0 - Swagger/OpenAPI documentation
- **Swagger UI** - Interactive API documentation

### Additional Libraries
- **Lombok** 1.18.36 - Java boilerplate reduction
- **JWT (JJWT)** 0.12.5 - Token generation and validation
- **Spring Mail** - Email sending
- **Jackson** - JSON processing

### Build & Deployment
- **Maven** - Build automation
- **Java 21** - Runtime environment
- **Tomcat 10.1.52** - Embedded server

---

## 📁 Project Structure

```
JournalApplication/
├── src/
│   ├── main/
│   │   ├── java/com/Learning/JournalApplication/
│   │   │   ├── JournalApplication.java          # Main application entry point
│   │   │   ├── Config/                          # Spring configuration classes
│   │   │   │   ├── JwtFilter.java
│   │   │   │   ├── RedisConfig.java
│   │   │   │   └── SpringSecurity.java
│   │   │   ├── Controller/                      # REST API controllers
│   │   │   │   ├── PublicControllernew.java     # Auth endpoints (signup/login)
│   │   │   │   ├── UserController.java          # User management endpoints
│   │   │   │   ├── JournalEntryControllerv2.java # Journal CRUD operations
│   │   │   │   ├── WeatherController.java       # Weather API endpoints
│   │   │   │   ├── AdminController.java         # Admin operations
│   │   │   │   └── KafkaController.java         # Kafka messaging endpoints
│   │   │   ├── Entity/                          # Data models
│   │   │   │   ├── User.java
│   │   │   │   ├── JournalEntry.java
│   │   │   │   └── Weather.java
│   │   │   ├── service/                         # Business logic services
│   │   │   │   ├── UserEntryService.java
│   │   │   │   ├── JournalEntryService.java
│   │   │   │   ├── WeatherService.java
│   │   │   │   ├── EmailService.java
│   │   │   │   ├── UserDetailsServiceImp.java
│   │   │   │   └── KafkaConsumerService.java
│   │   │   ├── reposetry/                       # Data access layer
│   │   │   │   ├── UserReposetory.java
│   │   │   │   └── journalEntryReposetory.java
│   │   │   ├── schedular/                       # Scheduled tasks
│   │   │   │   └── EmailSchedular.java
│   │   │   └── Utility/                         # Utility classes
│   │   │       └── JwtUtil.java
│   │   └── resources/
│   │       ├── application.yml              # Default configuration
│   │       ├── application-dev.yml          # Dev environment config
│   │       ├── application.properties       # Alternative config format
│   │       ├── logback.xml                  # Logging configuration
│   │       ├── static/                      # Static assets
│   │       └── templates/                   # HTML templates
│   └── test/
│       └── java/com/Learning/JournalApplication/
│           ├── JournalApplicationTests.java
│           └── serviceTest/                 # Service unit tests
├── pom.xml                                   # Maven dependencies
├── mvnw / mvnw.cmd                          # Maven wrapper scripts
└── README.md                                 # This file
```

---

## 📋 Prerequisites

- **Java 21** or higher
- **Maven 3.6+** or Maven wrapper
- **MongoDB 5.0+** running and accessible
- **Redis 6.0+** (optional, for caching)
- **Kafka** (optional, for async messaging)

---

## 🚀 Installation & Setup

### 1. Clone the Repository
```bash
git clone <repository-url>
cd JournalApplication
```

### 2. Build the Project
```bash
mvn clean install
```

### 3. Verify Dependencies
```bash
mvn dependency:tree
```

---

## ⚙️ Configuration

### MongoDB Configuration
Update `application.yml` or `application-dev.yml`:

```yaml
spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/journaldb
```

### Redis Configuration
```yaml
spring:
  data:
    redis:
      host: localhost
      port: 6379
```

### JWT Configuration
Set JWT secret in `application.yml`:

```yaml
jwt:
  secret: your-secret-key-here
  expiration: 3600000  # 1 hour in milliseconds
```

### Email Configuration
```yaml
spring:
  mail:
    host: smtp.gmail.com
    port: 587
    username: your-email@gmail.com
    password: your-app-password
    properties:
      mail.smtp.auth: true
      mail.smtp.starttls.enable: true
```

### Security Configuration
```yaml
spring:
  main:
    allow-bean-definition-overriding: true
  security:
    jwt:
      secret: your-jwt-secret-key
```

---

## 📚 API Documentation

### Swagger UI
Access interactive API documentation at:
```
http://localhost:8080/swagger-ui/index.html
```

### OpenAPI JSON
```
http://localhost:8080/v3/api-docs
```

### OpenAPI YAML
```
http://localhost:8080/v3/api-docs.yaml
```

---

## 🔌 API Endpoints

### 🔐 Authentication (Public)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/public/health_check` | Health check endpoint |
| POST | `/public/signup` | User registration |
| POST | `/public/login` | User login (returns JWT token) |

### 👤 User Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/user` | Get all users |
| POST | `/user` | Create new user |

### 📖 Journal Entries (Protected)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/journal` | Create new journal entry |
| GET | `/journal` | Get all journal entries |
| GET | `/journal/id/{id}` | Get journal entry by ID |
| DELETE | `/journal/id/{username}/{myId}` | Delete journal entry |

### 🌤️ Weather
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/weather/{city}` | Get weather for city |

### 📧 Email (Kafka)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/kafka/sendMessage` | Send message via Kafka |

### 👨‍💼 Admin
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/admin/**` | Admin-only endpoints |

---

## ▶️ Running the Application

### Using Maven
```bash
mvn spring-boot:run
```

### Using JAR
```bash
java -jar target/JournalApplication-0.0.1-SNAPSHOT.jar
```

### Using IDE (IntelliJ IDEA)
1. Right-click on `JournalApplication.java`
2. Select "Run 'JournalApplication.main()'"

### Development Profile
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"
```

---

## 🧪 Testing

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=JournalApplicationTests
```

### Run with Coverage
```bash
mvn clean test jacoco:report
```

---

## 🔐 Security Features

- **JWT Token Authentication** - Secure token-based authentication
- **Password Encryption** - BCrypt password hashing
- **Role-Based Access Control** - ADMIN and USER roles
- **CORS Configuration** - Controlled cross-origin requests
- **Swagger UI Authorization** - Protected API documentation

---

## 📝 Example API Calls

### 1. Sign Up
```bash
curl -X POST http://localhost:8080/public/signup \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "password": "secure_password",
    "emailID": "john@example.com"
  }'
```

### 2. Login
```bash
curl -X POST http://localhost:8080/public/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "password": "secure_password"
  }'
```

### 3. Create Journal Entry (with JWT token)
```bash
curl -X POST http://localhost:8080/journal \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "title": "My First Entry",
    "content": "Today was a great day!",
    "mood": "HAPPY"
  }'
```

### 4. Get Weather
```bash
curl -X GET http://localhost:8080/weather/London
```

---

## 🐛 Troubleshooting

### Bean Definition Override Error
**Error**: `Cannot register bean definition... since there is already... bound`

**Solution**: Add to `application.yml`:
```yaml
spring:
  main:
    allow-bean-definition-overriding: true
```

### MongoDB Connection Failed
- Ensure MongoDB is running on `localhost:27017`
- Check connection string in `application.yml`
- Verify MongoDB service is active

### Swagger UI 403 Forbidden
- Ensure Swagger endpoints are permitted in `SpringSecurity.java`
- Check CORS configuration
- Verify no conflicting security filters

### JWT Token Expired
- Token expiration can be configured in `application.yml`
- Default expiration: 1 hour
- Generate new token by logging in again

---

## 📚 Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security Reference](https://spring.io/projects/spring-security)
- [MongoDB Spring Data](https://spring.io/projects/spring-data-mongodb)
- [SpringDoc OpenAPI](https://springdoc.org/)
- [JWT JJWT](https://github.com/jwtk/jjwt)

---

## 📄 License

This project is licensed under the MIT License - see LICENSE file for details.

---

## 👥 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📞 Support

For issues, questions, or suggestions, please create an issue in the repository or contact the development team.

---

**Last Updated**: June 2026  
**Version**: 0.0.1-SNAPSHOT

