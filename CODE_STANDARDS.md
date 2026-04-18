# Code Standards and Best Practices

## Java Coding Standards

### 1. Naming Conventions

#### Classes
- PascalCase
- Suffix: Entity, DTO, VO, Service, ServiceImpl, Controller, Mapper
- Examples: `UserEntity`, `UserDTO`, `UserVO`, `UserService`, `UserServiceImpl`, `UserController`, `UserMapper`

#### Interfaces
- PascalCase
- Prefix: I (optional, depends on team)
- Examples: `UserService`, `IUserService`

#### Methods
- camelCase
- Verb + Noun pattern
- Examples: `getUserById()`, `saveUser()`, `deleteUserById()`

#### Variables
- camelCase
- Descriptive names
- Examples: `userName`, `password`, `isActive`

#### Constants
- UPPER_SNAKE_CASE
- Examples: `MAX_PAGE_SIZE`, `DEFAULT_PAGE_SIZE`

### 2. Package Structure

```
com.yourcompany.project
├── common/           # Public utilities, exceptions, constants
│   ├── annotation/
│   ├── config/
│   ├── constant/
│   ├── enums/
│   ├── exception/
│   ├── result/
│   ├── utils/
│   └── validation/
├── dao/              # Data access layer
│   ├── config/
│   ├── entity/
│   └── mapper/
├── service/          # Business logic layer
│   ├── converter/
│   ├── impl/
│   └── (service interfaces)
├── api/              # API layer
│   ├── config/
│   ├── controller/
│   ├── dto/
│   └── interceptor/
└── Application.java
```

### 3. Class Structure

#### Entity Class
```java
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("table_name")
public class User extends BaseEntity {
    private String username;
    private String password;
    private String email;
}
```

#### DTO Class
```java
@Data
@Schema(description = "User DTO")
public class UserDTO {
    @NotBlank(message = "Username cannot be empty")
    @Size(min = 3, max = 20)
    private String username;

    @NotBlank(message = "Password cannot be empty")
    private String password;
}
```

#### VO Class
```java
@Data
@Schema(description = "User VO")
public class UserVO {
    @Schema(description = "User ID")
    private Long id;

    @Schema(description = "Username")
    private String username;
}
```

#### Service Interface
```java
public interface UserService extends BaseService<User> {
    User getByUsername(String username);
    boolean register(User user);
}
```

#### Service Implementation
```java
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean register(User user) {
        // Implementation
    }
}
```

#### Controller
```java
@Tag(name = "User Management")
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Operation(summary = "Get user by ID")
    @GetMapping("/{id}")
    public Result<UserVO> getById(@PathVariable Long id) {
        // Implementation
    }
}
```

### 4. Best Practices

#### Exception Handling
- Use custom BusinessException for business logic errors
- Use global exception handler for consistent error responses
- Log exceptions with appropriate level (ERROR for unexpected, WARN for expected)

#### Transactions
- Use @Transactional with proper rollback configuration
- Keep transactions short and focused
- Avoid nested transactions when possible

#### Validation
- Validate at DTO level with Bean Validation annotations
- Use validation groups for different scenarios (Add, Update)
- Return clear error messages

#### Logging
- Use appropriate log levels (DEBUG, INFO, WARN, ERROR)
- Include relevant context in log messages
- Avoid logging sensitive information

#### Database
- Use MyBatis-Plus for CRUD operations
- Create custom queries in XML files for complex operations
- Use proper indexing for frequently queried columns
- Use logical delete for data that should be recoverable

### 5. API Design

#### RESTful Principles
- Use proper HTTP methods (GET, POST, PUT, DELETE)
- Use plural nouns for resource names
- Use proper HTTP status codes

#### Request/Response Format
```json
// Request
{
  "username": "john",
  "password": "password123"
}

// Success Response
{
  "code": 200,
  "message": "Operation successful",
  "data": {...},
  "timestamp": 1713408000000
}

// Error Response
{
  "code": 400,
  "message": "Invalid parameter",
  "data": null,
  "timestamp": 1713408000000
}
```

#### Pagination
- Use consistent pagination parameters (pageNum, pageSize)
- Return total count and total pages
- Include hasNext and hasPrevious flags

### 6. Security

#### Authentication
- Use Bearer token in Authorization header
- Validate token on every request
- Implement proper logout mechanism

#### Authorization
- Check permissions before executing operations
- Use role-based access control
- Implement method-level security where needed

#### Input Validation
- Validate all input parameters
- Sanitize user input to prevent injection
- Use parameterized queries for database operations

#### Sensitive Data
- Don't log passwords or sensitive information
- Mask sensitive data in responses
- Use HTTPS for all communications

### 7. Performance

#### Database
- Use appropriate indexes
- Optimize queries (avoid SELECT *)
- Use connection pooling
- Implement caching where appropriate

#### API
- Use pagination for large result sets
- Implement response caching
- Use compression for large responses
- Optimize JSON serialization

#### Code
- Avoid unnecessary object creation
- Use efficient data structures
- Implement lazy loading where appropriate

### 8. Testing

#### Unit Tests
- Test individual methods
- Mock dependencies
- Aim for high code coverage
- Test edge cases

#### Integration Tests
- Test component interactions
- Use test databases
- Test actual database queries

#### API Tests
- Test all endpoints
- Test with valid and invalid data
- Test authentication and authorization

### 9. Documentation

#### Code Comments
- Comment complex logic
- Use JavaDoc for public APIs
- Update comments when code changes

#### API Documentation
- Use Swagger/OpenAPI annotations
- Document all parameters
- Provide example requests and responses

### 10. Version Control

#### Git Workflow
- Use feature branches
- Write meaningful commit messages
- Review code before merging
- Use pull requests for code review

#### Commit Message Format
```
type(scope): subject

body

footer
```

Types: feat, fix, docs, style, refactor, test, chore

## Database Standards

### 1. Naming Conventions
- Table names: snake_case, plural (e.g., sys_users)
- Column names: snake_case (e.g., user_name)
- Primary key: id or {table_name}_id
- Foreign key: {referenced_table}_id
- Index: idx_{column_name}
- Unique index: uk_{column_name}

### 2. Table Design
- Use InnoDB engine
- Use utf8mb4 charset
- Include audit columns (create_time, update_time, create_by, update_by)
- Use logical delete (deleted column)
- Add comments to tables and columns

### 3. Index Design
- Create indexes for foreign keys
- Create indexes for frequently queried columns
- Avoid too many indexes (impacts insert performance)
- Use composite indexes for multi-column queries

## Maven Standards

### 1. Dependency Management
- Define versions in parent pom
- Use dependencyManagement for explicit versions
- Avoid duplicate dependencies
- Use appropriate scopes (provided, test, runtime)

### 2. Module Structure
- Follow clean architecture
- Minimize circular dependencies
- Use appropriate module granularity
- Define clear module responsibilities

### 3. Build Configuration
- Use profiles for different environments
- Configure plugins properly
- Use proper packaging type
- Configure tests appropriately

## Git Standards

### 1. Branch Naming
- feature/{feature-name}
- bugfix/{bug-description}
- hotfix/{hotfix-description}
- release/{version}

### 2. Commit Messages
```
feat(user): add user registration API
- Add UserRegisterDTO
- Add UserController.register()
- Add validation logic

Closes #123
```

### 3. Pull Request
- Small, focused changes
- Clear description
- Link to related issues
- Require code review

## Code Review Checklist

- [ ] Code follows naming conventions
- [ ] Code is properly formatted
- [ ] No commented out code
- [ ] No TODO comments without tickets
- [ ] Proper error handling
- [ ] Proper logging
- [ ] Security considerations addressed
- [ ] Performance considerations addressed
- [ ] Tests included
- [ ] Documentation updated
- [ ] No sensitive data in code
- [ ] No hardcoded values
- [ ] Proper exception handling
- [ ] Proper validation
- [ ] Follows SOLID principles
- [ ] No code duplication
