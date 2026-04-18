# Docker Deployment Guide

## Prerequisites
- Docker installed
- Docker Compose installed

## Quick Start

### 1. Build the Application
```bash
# Build the entire project
mvn clean package -DskipTests

# Or use the build script
./scripts/build.bat  # Windows
./scripts/build.sh   # Linux/Mac
```

### 2. Start with Docker Compose
```bash
# Start all services (MySQL + Application)
docker-compose up -d

# View logs
docker-compose logs -f

# Stop services
docker-compose down
```

### 3. Access the Application
- API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html
- MySQL: localhost:3306
  - Username: root
  - Password: root123

## Manual Docker Deployment

### Build Docker Image
```bash
docker build -t project-api:1.0.0 .
```

### Run MySQL Container
```bash
docker run -d \
  --name project-mysql \
  -e MYSQL_ROOT_PASSWORD=root123 \
  -e MYSQL_DATABASE=project_db \
  -p 3306:3306 \
  mysql:8.0
```

### Run Application Container
```bash
docker run -d \
  --name project-api \
  -e DB_HOST=<mysql-host> \
  -e DB_PORT=3306 \
  -e DB_NAME=project_db \
  -e DB_USERNAME=root \
  -e DB_PASSWORD=root123 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -p 8080:8080 \
  project-api:1.0.0
```

## Environment Variables

### Database Configuration
| Variable | Description | Default |
|----------|-------------|---------|
| DB_HOST | MySQL host | localhost |
| DB_PORT | MySQL port | 3306 |
| DB_NAME | Database name | project_db |
| DB_USERNAME | Database username | root |
| DB_PASSWORD | Database password | root123 |

### Application Configuration
| Variable | Description | Default |
|----------|-------------|---------|
| SPRING_PROFILES_ACTIVE | Spring profile | prod |
| SERVER_PORT | Server port | 8080 |
| JAVA_OPTS | JVM options | -Xms512m -Xmx1024m |

## Docker Compose Commands

```bash
# Start services
docker-compose up -d

# Stop services
docker-compose down

# Rebuild and start
docker-compose up -d --build

# View logs
docker-compose logs -f app

# Scale application
docker-compose up -d --scale app=3

# Remove volumes
docker-compose down -v
```

## Production Considerations

### Security
- Use secrets for sensitive data
- Enable HTTPS
- Configure firewall rules
- Use read-only containers where possible

### Performance
- Allocate appropriate memory to JVM
- Use multi-stage builds
- Enable caching
- Configure connection pooling

### Monitoring
- Enable health checks
- Set up log aggregation
- Monitor container metrics
- Set up alerts

### Backup
- Regular database backups
- Backup configuration
- Document recovery procedures

## Troubleshooting

### Container won't start
```bash
# Check logs
docker-compose logs app

# Check if ports are available
netstat -an | grep 8080
```

### Database connection failed
```bash
# Check MySQL is running
docker-compose ps

# Check MySQL logs
docker-compose logs mysql

# Test connection
docker exec -it project-mysql mysql -u root -p
```

### Out of memory
```bash
# Adjust JVM memory
docker-compose exec app env JAVA_OPTS="-Xms256m -Xmx512m" ...
```

## Advanced Configuration

### Custom Network
```yaml
networks:
  project-network:
    driver: bridge
    ipam:
      config:
        - subnet: 172.20.0.0/16
```

### Volume Mounts
```yaml
volumes:
  - ./logs:/app/logs
  - ./config:/app/config
```

### Resource Limits
```yaml
services:
  app:
    deploy:
      resources:
        limits:
          cpus: '1.0'
          memory: 1G
        reservations:
          cpus: '0.5'
          memory: 512M
```

## Cleanup

```bash
# Stop and remove containers
docker-compose down

# Remove volumes
docker-compose down -v

# Remove images
docker rmi project-api:1.0.0

# Remove all unused resources
docker system prune -a
```
