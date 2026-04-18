#!/bin/bash

#######################################
# SpringBoot Multi-Module Project
# Quick Startup Script
#######################################

set -e

echo "========================================"
echo " SpringBoot Multi-Module Project"
echo " Quick Startup Script"
echo "========================================"
echo ""

# Check Java
if ! command -v java &> /dev/null; then
    echo "[ERROR] Java is not installed or not in PATH"
    echo "Please install JDK 17 or higher"
    exit 1
fi

java -version

# Check Maven
if ! command -v mvn &> /dev/null; then
    echo "[ERROR] Maven is not installed or not in PATH"
    echo "Please install Maven 3.9 or higher"
    exit 1
fi

mvn -version

echo ""
echo "[INFO] Java and Maven are available"
echo ""

# Get script directory
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR"

# Clean and build
echo "[INFO] Building project..."
mvn clean install -DskipTests

if [ $? -ne 0 ]; then
    echo "[ERROR] Build failed"
    exit 1
fi

echo ""
echo "[SUCCESS] Build completed successfully"
echo ""

# Run application
echo "[INFO] Starting application..."
echo "[INFO] Access URLs:"
echo "  - API: http://localhost:8080"
echo "  - Swagger UI: http://localhost:8080/swagger-ui.html"
echo "  - Druid Monitor: http://localhost:8080/druid/"
echo ""
echo "Press Ctrl+C to stop the application"
echo ""

cd project-api
mvn spring-boot:run
