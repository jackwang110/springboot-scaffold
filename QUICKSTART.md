# Quick Start Guide

## 5-Minute Quick Start

### Step 1: Prerequisites
Make sure you have:
- JDK 17+
- Maven 3.9+
- MySQL 8.0+

### Step 2: Database Setup
```bash
mysql -u root -p < project-api/src/main/resources/sql/init.sql
```

### Step 3: Configure Database
Edit `project-api/src/main/resources/application-dev.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/project_db
    username: root
    password: your_password
```

### Step 4: Build the Project
```bash
mvn clean install -DskipTests
```

### Step 5: Run the Application
```bash
cd project-api
mvn spring-boot:run
```

### Step 6: Access APIs
Open your browser and visit:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Base**: http://localhost:8080/api/users
- **Health Check**: http://localhost:8080/api/health

## First API Call

### Register a User
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "password123",
    "realName": "Test User",
    "email": "test@example.com",
    "phone": "13800138000"
  }'
```

### Get User by ID
```bash
curl http://localhost:8080/api/users/1
```

### Query Users with Pagination
```bash
curl "http://localhost:8080/api/users?pageNum=1&pageSize=10"
```

## Next Steps

### 1. Explore the Code
- Read `README.md` for full documentation
- Check `CODE_STANDARDS.md` for best practices
- Review the module structure in `/docs`

### 2. Customize the Project
- Replace `com.yourcompany.project` with your actual package
- Update database configuration
- Add your business logic in `project-service`
- Create new controllers in `project-api`

### 3. Add New Modules
1. Create module directory
2. Add pom.xml with dependencies
3. Register in root pom.xml
4. Update dependencies

### 4. Enable Docker
```bash
docker-compose up -d
```

## Common Issues

### Issue: Port already in use
```bash
# Find and kill the process using port 8080
netstat -ano | findstr :8080
taskkill /PID <pid> /F
```

### Issue: Database connection failed
```bash
# Check MySQL is running
mysql -u root -p

# Verify credentials
mysql -u root -p -e "SHOW DATABASES;"
```

### Issue: Build failed
```bash
# Clean Maven cache
mvn dependency:purge-local-repository
mvn clean install -DskipTests
```

## Project Structure Overview

```
project-api/          # REST Controllers, Swagger
  └─ src/main/java/com/yourcompany/project/api
      ├─ controller/     # API endpoints
      ├─ dto/            # Request/Response DTOs
      └─ config/         # Configuration classes

project-service/      # Business Logic
  └─ src/main/java/com/yourcompany/project/service
      ├─ impl/          # Service implementations
      └─ converter/     # Object converters

project-dao/          # Data Access
  └─ src/main/java/com/yourcompany/project/dao
      ├─ entity/        # Database entities
      ├─ mapper/        # MyBatis mappers
      └─ config/        # MyBatis-Plus config

project-common/       # Shared Utilities
  └─ src/main/java/com/yourcompany/project/common
      ├─ exception/     # Exception handling
      ├─ result/        # Unified response
      ├─ utils/         # Utility classes
      └─ constant/      # Constants
```

## Key Features

✅ Unified API response format
✅ Global exception handling
✅ Parameter validation
✅ Swagger API documentation
✅ MyBatis-Plus ORM
✅ Druid connection pool
✅ Logical delete
✅ Auto-fill timestamps
✅ Optimistic locking
✅ Pagination support
✅ Authentication interceptor
✅ CORS configuration
✅ Docker deployment
✅ Multi-environment support

## Need Help?

- **Documentation**: https://docs.yourcompany.com
- **API Support**: support@yourcompany.com
- **GitHub Issues**: https://github.com/yourcompany/project/issues

## What's Next?

1. ✅ Set up the project
2. ✅ Run the application
3. ✅ Test the APIs
4. ➡️ Add your business logic
5. ➡️ Configure for production
6. ➡️ Deploy with Docker
