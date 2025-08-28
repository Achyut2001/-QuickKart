@echo off
echo 🔍 Health Check for E-commerce Microservices
echo =============================================
echo.

REM Check Docker services
echo 📋 Checking Docker services...
docker ps --format "table {{.Names}}\t{{.Status}}\t{{.Ports}}"
echo.

REM Check if ports are accessible
echo 🌐 Checking service endpoints...
echo.

echo 🔍 Eureka Server (Port 8761)...
curl -s http://localhost:8761/actuator/health >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Eureka Server is running
) else (
    echo ❌ Eureka Server is not accessible
)
echo.

echo 🌐 API Gateway (Port 8080)...
curl -s http://localhost:8080/actuator/health >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ API Gateway is running
) else (
    echo ❌ API Gateway is not accessible
)
echo.

echo 🔐 Auth Service (Port 8081)...
curl -s http://localhost:8081/actuator/health >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Auth Service is running
) else (
    echo ❌ Auth Service is not accessible
)
echo.

echo ❤️ Wishlist Service (Port 8082)...
curl -s http://localhost:8082/actuator/health >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Wishlist Service is running
) else (
    echo ❌ Wishlist Service is not accessible
)
echo.

echo 🔍 Search Service (Port 8083)...
curl -s http://localhost:8083/actuator/health >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Search Service is running
) else (
    echo ❌ Search Service is not accessible
)
echo.

echo 📍 Location Availability Service (Port 8084)...
curl -s http://localhost:8084/actuator/health >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Location Availability Service is running
) else (
    echo ❌ Location Availability Service is not accessible
)
echo.

echo 🎯 Recommendation Service (Port 8085)...
curl -s http://localhost:8085/actuator/health >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Recommendation Service is running
) else (
    echo ❌ Recommendation Service is not accessible
)
echo.

echo 🐳 Infrastructure Services...
echo.

echo 📊 PostgreSQL (Port 5432)...
docker exec postgres pg_isready -U postgres >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ PostgreSQL is accessible
) else (
    echo ❌ PostgreSQL is not accessible
)

echo 🔴 Redis (Port 6379)...
docker exec redis redis-cli ping >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Redis is accessible
) else (
    echo ❌ Redis is not accessible
)

echo 🔍 Elasticsearch (Port 9200)...
curl -s http://localhost:9200 >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Elasticsearch is accessible
) else (
    echo ❌ Elasticsearch is not accessible
)

echo 📊 Kibana (Port 5601)...
curl -s http://localhost:5601 >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Kibana is accessible
) else (
    echo ❌ Kibana is not accessible
)

echo 📢 Kafka (Port 9092)...
docker exec kafka kafka-topics.sh --list --bootstrap-server localhost:9092 >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Kafka is accessible
) else (
    echo ❌ Kafka is not accessible
)

echo 🖥️ Kafka UI (Port 8086)...
curl -s http://localhost:8086 >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Kafka UI is accessible
) else (
    echo ❌ Kafka UI is not accessible
)

echo.
echo =============================================
echo 🎉 Health check completed!
echo.
pause
