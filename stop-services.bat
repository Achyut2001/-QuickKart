@echo off
echo 🛑 Stopping all E-commerce Microservices...

REM Stop all Java processes (microservices)
echo 📱 Stopping Java microservices...
taskkill /f /im java.exe >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ All Java services stopped
) else (
    echo ℹ️ No Java services were running
)

REM Stop Maven processes
echo 📦 Stopping Maven processes...
taskkill /f /im mvn.exe >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ All Maven processes stopped
) else (
    echo ℹ️ No Maven processes were running
)

REM Stop Gradle processes
echo 🏗️ Stopping Gradle processes...
taskkill /f /im gradlew.exe >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ All Gradle processes stopped
) else (
    echo ℹ️ No Gradle processes were running
)

REM Stop Docker Compose services
echo 🐳 Stopping Docker Compose services...
cd "2E-commerace"
docker-compose down
if %errorlevel% equ 0 (
    echo ✅ Docker Compose services stopped
) else (
    echo ℹ️ Docker Compose services were not running
)
cd ..

echo.
echo 🎉 All services stopped successfully!
echo.
pause
