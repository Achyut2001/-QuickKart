@echo off
echo 🧹 Cleaning up existing Docker containers and volumes...

REM Stop and remove existing containers
echo 📦 Stopping existing containers...
docker stop elasticsearch kibana kafka zookeeper postgres redis kafka-ui >nul 2>&1
docker rm elasticsearch kibana kafka zookeeper postgres redis kafka-ui >nul 2>&1

REM Remove existing volumes
echo 🗑️ Removing existing volumes...
docker volume rm 2e-commerace_elasticsearch_data >nul 2>&1
docker volume rm 2e-commerace_postgres_data >nul 2>&1

REM Remove existing networks
echo 🌐 Removing existing networks...
docker network rm 2e-commerace_ecommerce-network >nul 2>&1

echo ✅ Cleanup completed successfully!
echo.
echo 🚀 Now you can run: start-services.bat
echo.
pause
