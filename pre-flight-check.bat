@echo off
echo 🔍 Pre-flight Check for E-commerce Microservices
echo ===============================================
echo.

REM Check Java version
echo 📋 Checking Java installation...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Java is not installed or not in PATH
    echo 📥 Please install Java 21+ and add to PATH
    pause
    exit /b 1
)

for /f "tokens=3" %%g in ('java -version 2^>^&1 ^| findstr /i "version"') do (
    set JAVA_VERSION=%%g
)
echo ✅ Java version: %JAVA_VERSION%
echo.

REM Check Maven
echo 📦 Checking Maven installation...
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Maven is not installed or not in PATH
    echo 📥 Please install Maven 3.8+ and add to PATH
    pause
    exit /b 1
)
echo ✅ Maven is available
echo.

REM Check Docker
echo 🐳 Checking Docker installation...
docker --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Docker is not installed or not in PATH
    echo 📥 Please install Docker Desktop
    pause
    exit /b 1
)
echo ✅ Docker is available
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

REM Check Node.js
echo 🟢 Checking Node.js installation...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Node.js is not installed or not in PATH
    echo 📥 Please install Node.js 16+ and add to PATH
    pause
    exit /b 1
)
echo ✅ Node.js is available
echo.

REM Check npm
echo 📦 Checking npm installation...
npm --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ npm is not available
    echo 📥 Please check your Node.js installation
    pause
    exit /b 1
)
echo ✅ npm is available
echo.

REM Check required ports
echo 🔌 Checking port availability...
echo.

echo 📍 Port 8761 (Eureka Server)...
netstat -an | findstr :8761 >nul 2>&1
if %errorlevel% equ 0 (
    echo ❌ Port 8761 is already in use
    echo 🔍 Please check what's using this port
) else (
    echo ✅ Port 8761 is available
)

echo 📍 Port 8080 (API Gateway)...
netstat -an | findstr :8080 >nul 2>&1
if %errorlevel% equ 0 (
    echo ❌ Port 8080 is already in use
    echo 🔍 Please check what's using this port
) else (
    echo ✅ Port 8080 is available
)

echo 📍 Port 8081 (Auth Service)...
netstat -an | findstr :8081 >nul 2>&1
if %errorlevel% equ 0 (
    echo ❌ Port 8081 is already in use
    echo 🔍 Please check what's using this port
) else (
    echo ✅ Port 8081 is available
)

echo 📍 Port 8082 (Wishlist Service)...
netstat -an | findstr :8082 >nul 2>&1
if %errorlevel% equ 0 (
    echo ❌ Port 8082 is already in use
    echo 🔍 Please check what's using this port
) else (
    echo ✅ Port 8082 is available
)

echo 📍 Port 8083 (Search Service)...
netstat -an | findstr :8083 >nul 2>&1
if %errorlevel% equ 0 (
    echo ❌ Port 8083 is already in use
    echo 🔍 Please check what's using this port
) else (
    echo ✅ Port 8083 is available
)

echo 📍 Port 8084 (Location Service)...
netstat -an | findstr :8084 >nul 2>&1
if %errorlevel% equ 0 (
    echo ❌ Port 8084 is already in use
    echo 🔍 Please check what's using this port
) else (
    echo ✅ Port 8084 is available
)

echo 📍 Port 8085 (Recommendation Service)...
netstat -an | findstr :8085 >nul 2>&1
if %errorlevel% equ 0 (
    echo ❌ Port 8085 is already in use
    echo 🔍 Please check what's using this port
) else (
    echo ✅ Port 8085 is available
)

echo 📍 Port 3000 (Frontend)...
netstat -an | findstr :3000 >nul 2>&1
if %errorlevel% equ 0 (
    echo ❌ Port 3000 is already in use
    echo 🔍 Please check what's using this port
) else (
    echo ✅ Port 3000 is available
)

echo.
echo ===============================================
echo 🎉 Pre-flight check completed!
echo.
echo 📋 Summary:
echo    • Java: ✅ Available
echo    • Maven: ✅ Available  
echo    • Docker: ✅ Running
echo    • Node.js: ✅ Available
echo    • npm: ✅ Available
echo    • Ports: ✅ Checked
echo.
echo 🚀 You can now run: start-services.bat
echo.
pause
