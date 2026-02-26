# Knowledge Sharing Platform - Backend

A Spring Boot REST API backend for a knowledge sharing platform with AI-powered content enhancement using Google Gemini AI.

## 🏗️ Approach

### Architecture Overview
- **Framework**: Spring Boot 3.5.11 with Java 21
- **Architecture Pattern**: Layered Architecture (Controller → Service → Repository → Entity)
- **Security**: JWT-based authentication with Spring Security
- **Database**: MySQL with JPA/Hibernate
- **AI Integration**: Google Gemini AI for content enhancement
- **API Documentation**: OpenAPI 3.0 with Swagger UI

### Folder Structure
```
src/main/java/com/knowledge/
├── config/                 # Configuration classes
│   ├── CorsConfig.java     # CORS configuration
│   ├── SecurityConfig.java # Security & JWT configuration
│   ├── SwaggerConfig.java  # API documentation config
│   └── ...
├── controller/             # REST API endpoints
│   ├── ArticleController.java
│   ├── AuthController.java
│   └── AIController.java
├── dto/                    # Data Transfer Objects
│   ├── ArticleRequest.java
│   ├── ArticleResponse.java
│   ├── AIRequest.java
│   └── ...
├── entities/               # JPA entities
│   ├── Article.java
│   └── User.java
├── repository/             # Data access layer
│   ├── ArticleRepository.java
│   └── UserRepository.java
├── service/                # Business logic layer
│   ├── ArticleService.java
│   ├── AuthService.java
│   └── AIService.java
├── security/               # JWT utilities
│   ├── JwtUtil.java
│   └── JwtFilter.java
└── exception/              # Global exception handling
    ├── GlobalExceptionHandler.java
    └── ...
```

### Key Design Decisions
1. **JWT Authentication**: Stateless authentication for scalability
2. **Layered Architecture**: Clear separation of concerns
3. **DTO Pattern**: Separate request/response objects from entities
4. **Builder Pattern**: Using Lombok for clean object creation
5. **AI Integration**: Fallback mechanism when API key is not configured
6. **Global Exception Handling**: Centralized error management
7. **CORS Configuration**: Frontend integration support

## 🤖 AI Usage

### AI Tools Used
- **Google Gemini AI**: Primary AI service for content enhancement
- **ChatGPT**: Used for initial project structure and boilerplate code generation
- **GitHub Copilot**: Code completion and method implementations

### Where AI Helped

#### Code Generation
- **Initial Spring Boot Setup**: Used ChatGPT to generate project structure with Maven dependencies
- **Entity Classes**: AI-generated JPA entities with proper annotations and relationships
- **Repository Interfaces**: Generated Spring Data JPA repository methods
- **DTO Classes**: Created request/response DTOs with validation annotations

#### API Design
- **REST Endpoints**: AI suggested RESTful API design patterns and HTTP status codes
- **Controller Methods**: Generated CRUD operations with proper exception handling
- **Request/Response Mapping**: AI helped design clean API contracts

#### AI Service Implementation
- **Gemini Integration**: Used AI to understand Gemini API structure and implement HTTP client
- **Prompt Engineering**: AI helped craft effective prompts for content improvement, summarization, and tag generation
- **Fallback Logic**: Implemented mock responses when API key is unavailable

#### SQL Queries
- **Custom Repository Methods**: AI generated complex JPA queries for search functionality
- **Database Schema**: Optimized table relationships and indexing strategies

### Manual Review & Corrections
- **Security Configuration**: Manually reviewed and hardened JWT implementation
- **Error Handling**: Added comprehensive exception handling and validation
- **AI Service Optimization**: Refined prompt engineering for better AI responses
- **Database Configuration**: Manually configured connection pooling and transaction management
- **CORS Policy**: Customized CORS settings for production security
- **Logging**: Added structured logging throughout the application

**Example**: "Used ChatGPT to generate initial Spring Boot boilerplate and entity relationships, then manually optimized security configuration, added comprehensive error handling, and implemented custom AI service with fallback mechanisms."

## 🚀 Setup Instructions

### Prerequisites
- **Java 21** or higher
- **Maven 3.6+**
- **MySQL 8.0+**
- **Google Gemini API Key** (optional - falls back to mock responses)

### Environment Variables
Create a `.env` file or set the following environment variables:

```bash
# Database Configuration
DB_URL=jdbc:mysql://localhost:3306/knowledge_sharing_db
DB_USERNAME=root
DB_PASSWORD=your_password

# JWT Configuration
JWT_SECRET=your-super-secret-jwt-key-here
JWT_EXPIRATION=86400000

# Google Gemini AI (Optional)
GEMINI_API_KEY=your-gemini-api-key-here
```

### Backend Setup

#### 1. Clone and Navigate
```bash
git clone <repository-url>
cd knowledge-sharing-platform-backend
```

#### 2. Database Setup
```sql
-- Create database
CREATE DATABASE knowledge_sharing_db;

-- Grant permissions (if needed)
GRANT ALL PRIVILEGES ON knowledge_sharing_db.* TO 'root'@'localhost';
FLUSH PRIVILEGES;
```

#### 3. Configure Application Properties
Update `src/main/resources/application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/knowledge_sharing_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=your_password

# JWT Configuration
jwt.secret=your-super-secret-jwt-key-here
jwt.expiration=86400000

# Google Gemini AI Configuration
gemini.api.key=your-gemini-api-key-here
```

#### 4. Install Dependencies & Run
```bash
# Install dependencies
mvn clean install

# Run the application
mvn spring-boot:run

# Or run the JAR file
java -jar target/knowledge-sharing-platform-backend-0.0.1-SNAPSHOT.jar
```

#### 5. Verify Installation
- **Application**: http://localhost:8080
- **API Documentation**: http://localhost:8080/swagger-ui.html
- **Health Check**: http://localhost:8080/actuator/health (if actuator is enabled)

### API Endpoints

#### Authentication
- `POST /api/auth/signup` - User registration
- `POST /api/auth/login` - User login

#### Articles
- `GET /api/articles/public` - Get all articles
- `GET /api/articles/public/{id}` - Get article by ID
- `POST /api/articles` - Create article (authenticated)
- `PUT /api/articles/{id}` - Update article (authenticated)
- `DELETE /api/articles/{id}` - Delete article (authenticated)
- `GET /api/articles/my-articles` - Get user's articles (authenticated)
- `GET /api/articles/public/search` - Search articles

#### AI Enhancement
- `POST /api/ai/process` - AI content processing (improve, summarize, suggest tags/title)

### Testing
```bash
# Run all tests
mvn test

# Run with coverage
mvn test jacoco:report
```

### Production Deployment
1. **Build Production JAR**:
   ```bash
   mvn clean package -Pprod
   ```

2. **Environment Variables**: Set production environment variables
3. **Database**: Configure production MySQL instance
4. **Security**: Update CORS origins for production frontend URL
5. **Monitoring**: Add application monitoring and logging

### Troubleshooting
- **Database Connection**: Ensure MySQL is running and credentials are correct
- **Port Conflicts**: Change server port in application.properties if 8080 is occupied
- **AI Features**: AI features work with mock responses if Gemini API key is not configured
- **CORS Issues**: Update CORS configuration for your frontend domain

---

**Note**: This backend is designed to work with a React frontend. Ensure both applications are running for full functionality.