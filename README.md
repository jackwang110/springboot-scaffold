# Enterprise SpringBoot Multi-Module Project Scaffold

A production-ready, enterprise-level SpringBoot multi-module Maven project scaffold with clean architecture and best practices.

## Project Structure

```
springboot-scaffold/
├── pom.xml                          # Root pom - dependency management
├── project-parent/                  # Parent module - plugin management
├── project-common/                  # Common module - utilities, exceptions, constants
├── project-dao/                     # DAO module - MyBatis-Plus, entities, mappers
├── project-service/                # Service module - business logic, transactions
└── project-api/                     # API module - controllers, DTOs, Swagger
```

## Module Description

### 1. project-parent (Parent Module)
- Unified dependency version management
- Plugin configuration and management
- Build profile definitions

### 2. project-common (Common Module)
- **Utils**: DateUtil, StringUtil, BeanUtil, PageUtil
- **Exception**: BusinessException, GlobalExceptionHandler
- **Result**: Result<T>, ResultCode
- **Enums**: StatusEnum, etc.
- **Constants**: SystemConstant
- **Annotations**: LogAnnotation

### 3. project-dao (DAO Module)
- MyBatis-Plus configuration
- Entity classes (BaseEntity, User)
- Mapper interfaces and XML
- Auto-fill handlers
- Pagination, optimistic lock plugins

### 4. project-service (Service Module)
- BaseService interface
- Service implementations
- Transaction management
- Business logic layer

### 5. project-api (API Module)
- REST Controllers
- DTO/VO classes
- Swagger/OpenAPI configuration
- Interceptors (AuthInterceptor)
- WebMvc configuration
- Actuator endpoints

## Technology Stack

| Component | Technology | Version |
|-----------|-----------|---------|
| Java | JDK | 17 |
| Framework | Spring Boot | 3.2.x |
| Build Tool | Maven | 3.9+ |
| ORM | MyBatis-Plus | 3.5.x |
| Database | MySQL | 8.0 |
| Connection Pool | Druid | 1.2.x |
| API Docs | SpringDoc OpenAPI | 2.3.x |
| Validation | Hibernate Validator | - |
| Utils | Hutool | 5.8.x |
| JSON | FastJSON2 | 2.0.x |

## Getting Started

### Prerequisites
- JDK 17+
- Maven 3.9+
- MySQL 8.0+
- IDE (IntelliJ IDEA recommended)

### Database Setup
1. Create database and tables:
```bash
mysql -u root -p < project-api/src/main/resources/sql/init.sql
```

2. Configure database connection in `application-dev.yml`

### Build Project
```bash
mvn clean install -DskipTests
```

### Run Application
```bash
cd project-api
mvn spring-boot:run
```

Or run the JAR directly:
```bash
java -jar project-api/target/project-api-1.0.0-SNAPSHOT.jar
```

### Access Endpoints
- API Base URL: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html
- Druid Monitor: http://localhost:8080/druid/
  - Username: admin
  - Password: admin123
- Actuator: http://localhost:8080/actuator/health

## API Examples

### User Management

#### Register User
```bash
POST /api/users/register
Content-Type: application/json

{
  "username": "newuser",
  "password": "password123",
  "realName": "New User",
  "email": "newuser@example.com",
  "phone": "13900139000"
}
```

#### Get User by ID
```bash
GET /api/users/1
```

#### Query Users with Pagination
```bash
GET /api/users?pageNum=1&pageSize=10&username=john&status=1
```

#### Update User
```bash
PUT /api/users/1
Content-Type: application/json

{
  "id": 1,
  "realName": "Updated Name",
  "email": "updated@example.com"
}
```

#### Delete User
```bash
DELETE /api/users/1
```

## Project Features

### 1. Unified Return Format
```json
{
  "code": 200,
  "message": "Operation successful",
  "data": {...},
  "timestamp": 1713408000000
}
```

### 2. Global Exception Handling
- BusinessException
- ValidationException
- MethodArgumentNotValidException
- ConstraintViolationException

### 3. Parameter Validation
- DTO level validation annotations
- Global exception handler for validation errors

### 4. Database Features
- Automatic fill (create_time, update_time, etc.)
- Logical delete
- Optimistic locking
- Pagination

### 5. API Documentation
- Swagger UI integration
- OpenAPI 3.0 specification
- Automatic API documentation generation

### 6. Security
- Authentication interceptor
- CORS configuration
- Request validation

## Configuration Profiles

| Profile | Description |
|---------|-------------|
| dev | Development environment |
| test | Test environment |
| prod | Production environment |

### Run with Specific Profile
```bash
java -jar project-api-1.0.0-SNAPSHOT.jar --spring.profiles.active=prod
```

## Development Guidelines

### Package Naming
- Base package: `com.yourcompany.project`
- Replace with your actual company/project name

### Module Dependencies
```
project-api
    └── project-service
        └── project-dao
            └── project-common
```

### Code Conventions
- Follow Alibaba Java Development Manual
- Use Lombok to reduce boilerplate
- Prefer interface-based design
- Use DTO/VO for API layer
- Keep entities in DAO layer

### Naming Conventions
| Type | Convention | Example |
|------|------------|---------|
| Class | PascalCase | UserService |
| Method | camelCase | getUserById |
| Variable | camelCase | userName |
| Constant | UPPER_SNAKE_CASE | MAX_PAGE_SIZE |
| Package | lowercase | com.yourcompany |

## Database Configuration

### Druid Monitor
Access Druid SQL monitoring at: http://localhost:8080/druid/

### Recommended Production Settings
- Connection pool: 10-50 connections
- Enable SQL firewall
- Configure slow query logging
- Set appropriate timeout values

## Performance Optimization

### Suggestions
1. Enable Redis caching for frequently accessed data
2. Use database connection pooling properly
3. Implement query result caching
4. Optimize SQL queries with proper indexing
5. Use async processing for time-consuming tasks
6. Configure appropriate log levels

## Testing

### Run Unit Tests
```bash
mvn test
```

### Run with Coverage
```bash
mvn test jacoco:report
```

## Deployment

### Build JAR
```bash
mvn clean package -DskipTests
```

### Environment Variables
```bash
export DB_HOST=localhost
export DB_PORT=3306
export DB_NAME=project_db
export DB_USERNAME=root
export DB_PASSWORD=your_password
export SERVER_PORT=8080
```

### Run in Production
```bash
java -Xms512m -Xmx1024m -jar project-api-1.0.0-SNAPSHOT.jar --spring.profiles.active=prod
```

## Troubleshooting

### Common Issues
1. **Database connection failed**: Check database credentials and network connectivity
2. **Port already in use**: Change server port in configuration
3. **Mapper not found**: Ensure @MapperScan is configured correctly
4. **Swagger not accessible**: Check springdoc configuration

### Logs Location
- Console: logs/project-api.log
- Error logs: logs/project-api-error.log

## License
This project is licensed under the Apache License 2.0.

## Support
For support and questions, please contact:
- Email: support@yourcompany.com
- Documentation: https://docs.yourcompany.com

## Version History
- **1.0.0** (2024-04-18)
  - Initial release
  - Multi-module architecture
  - MyBatis-Plus integration
  - Swagger API documentation
  - Global exception handling
