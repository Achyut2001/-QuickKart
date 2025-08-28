@echo off
setlocal enabledelayedexpansion

echo 🚀 Starting E-commerce Microservices Architecture...
echo.

REM Check if Docker is running
echo 📋 Checking Docker status...
docker info >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Docker is not running. Please start Docker Desktop first.
    pause
    exit /b 1
)
echo ✅ Docker is running
echo.

REM Clean up any existing containers to avoid conflicts
echo 🧹 Cleaning up existing containers to avoid conflicts...
docker stop elasticsearch kibana kafka zookeeper postgres redis kafka-ui >nul 2>&1
docker rm elasticsearch kibana kafka zookeeper postgres redis kafka-ui >nul 2>&1
echo ✅ Cleanup completed
echo.

REM Start infrastructure services
echo 🐳 Starting infrastructure services with Docker Compose...
cd "2E-commerace"
docker-compose up -d
if %errorlevel% neq 0 (
    echo ❌ Failed to start Docker Compose services
    pause
    exit /b 1
)
echo ✅ Infrastructure services started
cd ..
echo.

REM Wait for services to be ready
echo ⏳ Waiting for services to be ready...
timeout /t 30 /nobreak >nul

REM Wait for Kafka to be ready
echo ⏳ Waiting for Kafka to be ready...
:wait_kafka
docker exec kafka kafka-topics.sh --list --bootstrap-server localhost:9092 >nul 2>&1
if %errorlevel% neq 0 (
    echo ⏳ Kafka not ready yet, waiting...
    timeout /t 10 /nobreak >nul
    goto wait_kafka
)
echo ✅ Kafka is ready

REM Create Kafka topics
echo 📢 Creating Kafka topics...
docker exec kafka kafka-topics.sh --create --if-not-exists --bootstrap-server localhost:9092 --replication-factor 1 --partitions 1 --topic search-events
docker exec kafka kafka-topics.sh --create --if-not-exists --bootstrap-server localhost:9092 --replication-factor 1 --partitions 1 --topic wishlist-changed
docker exec kafka kafka-topics.sh --create --if-not-exists --bootstrap-server localhost:9092 --replication-factor 1 --partitions 1 --topic product-availability
echo ✅ Kafka topics created
echo.

REM Build and Start Eureka Server
echo 🔍 Building and Starting Eureka Server...
cd eureka-server
echo Building Eureka Server...
mvn clean compile
if %errorlevel% neq 0 (
    echo ❌ Failed to build Eureka Server
    pause
    exit /b 1
)
start "Eureka Server" cmd /k "mvn spring-boot:run"
cd ..
echo ✅ Eureka Server started
echo.

REM Wait for Eureka to be ready
echo ⏳ Waiting for Eureka Server to be ready...
:wait_eureka
curl -s http://localhost:8761/actuator/health >nul 2>&1
if %errorlevel% neq 0 (
    echo ⏳ Eureka not ready yet, waiting...
    timeout /t 5 /nobreak >nul
    goto wait_eureka
)
echo ✅ Eureka Server is ready

REM Build and Start API Gateway
echo 🌐 Building and Starting API Gateway...
cd api-gateway
echo Building API Gateway...
mvn clean compile
if %errorlevel% neq 0 (
    echo ❌ Failed to build API Gateway
    pause
    exit /b 1
)
start "API Gateway" cmd /k "mvn spring-boot:run"
cd ..
echo ✅ API Gateway started
echo.

REM Wait for API Gateway to be ready
echo ⏳ Waiting for API Gateway to be ready...
:wait_gateway
curl -s http://localhost:8080/actuator/health >nul 2>&1
if %errorlevel% neq 0 (
    echo ⏳ API Gateway not ready yet, waiting...
    timeout /t 5 /nobreak >nul
    goto wait_gateway
)
echo ✅ API Gateway is ready

REM Build and Start Auth Service
echo 🔐 Building and Starting Auth Service...
cd auth-service
echo Building Auth Service...
mvn clean compile
if %errorlevel% neq 0 (
    echo ❌ Failed to build Auth Service
    pause
    exit /b 1
)
start "Auth Service" cmd /k "mvn spring-boot:run"
cd ..
echo ✅ Auth Service started
echo.

REM Wait for Auth Service to be ready
echo ⏳ Waiting for Auth Service to be ready...
:wait_auth
curl -s http://localhost:8081/actuator/health >nul 2>&1
if %errorlevel% neq 0 (
    echo ⏳ Auth Service not ready yet, waiting...
    timeout /t 5 /nobreak >nul
    goto wait_auth
)
echo ✅ Auth Service is ready

REM Build and Start Wishlist Service
echo ❤️ Building and Starting Wishlist Service...
cd wishlist-service
echo Building Wishlist Service...
mvn clean compile
if %errorlevel% neq 0 (
    echo ❌ Failed to build Wishlist Service
    pause
    exit /b 1
)
start "Wishlist Service" cmd /k "mvn spring-boot:run"
cd ..
echo ✅ Wishlist Service started
echo.

REM Build and Start Search Service
echo 🔍 Building and Starting Search Service...
cd search-service
echo Building Search Service...
mvn clean compile
if %errorlevel% neq 0 (
    echo ❌ Failed to build Search Service
    pause
    exit /b 1
)
start "Search Service" cmd /k "mvn spring-boot:run"
cd ..
echo ✅ Search Service started
echo.

REM Build and Start Location Availability Service
echo 📍 Building and Starting Location Availability Service...
cd "2E-commerace\LocationAvailabilityService"
echo Building Location Availability Service...
gradlew clean build
if %errorlevel% neq 0 (
    echo ❌ Failed to build Location Availability Service
    pause
    exit /b 1
)
start "Location Availability Service" cmd /k "gradlew bootRun"
cd ..
echo ✅ Location Availability Service started
echo.

REM Build and Start Recommendation Service
echo 🎯 Building and Starting Recommendation Service...
cd recommendation-service
echo Building Recommendation Service...
mvn clean compile
if %errorlevel% neq 0 (
    echo ❌ Failed to build Recommendation Service
    pause
    exit /b 1
)
start "Recommendation Service" cmd /k "mvn spring-boot:run"
cd ..
echo ✅ Recommendation Service started
echo.

echo.
echo 🎉 All services started successfully!
echo.
echo 📱 Service URLs:
echo    • Eureka Server: http://localhost:8761
echo    • API Gateway: http://localhost:8080
echo    • Auth Service: http://localhost:8081
echo    • Wishlist Service: http://localhost:8082
echo    • Search Service: http://localhost:8083
echo    • Location Availability Service: http://localhost:8084
echo    • Recommendation Service: http://localhost:8085
echo.
echo 🐳 Infrastructure Services:
echo    • PostgreSQL: localhost:5432
echo    • Redis: localhost:6379
echo    • Elasticsearch: http://localhost:9200
echo    • Kibana: http://localhost:5601
echo    • Kafka: localhost:9092
echo    • Kafka UI: http://localhost:8086/ui
echo.
echo 🛑 To stop all services, run: stop-services.bat
echo.
echo 🎨 Frontend Application:
echo    • React App: http://localhost:3000
echo    • To start frontend: cd frontend && start-frontend.bat
echo.
pause
