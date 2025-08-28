@echo off
echo 🎨 Starting React Frontend Application...

REM Check if Node.js is installed
echo 📋 Checking Node.js installation...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Node.js is not installed. Please install Node.js first.
    echo 📥 Download from: https://nodejs.org/
    pause
    exit /b 1
)

REM Check if npm is available
npm --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ npm is not available. Please check your Node.js installation.
    pause
    exit /b 1
)

echo ✅ Node.js and npm are available
echo.

REM Check if node_modules exists, if not install dependencies
if not exist "node_modules" (
    echo 📦 Installing dependencies...
    npm install
    if %errorlevel% neq 0 (
        echo ❌ Failed to install dependencies
        pause
        exit /b 1
    )
    echo ✅ Dependencies installed
) else (
    echo ℹ️ Dependencies already installed
)

REM Create .env file if it doesn't exist
if not exist ".env" (
    echo 🔧 Creating .env file...
    echo REACT_APP_API_BASE_URL=http://localhost:8080 > .env
    echo ✅ .env file created
) else (
    echo ℹ️ .env file already exists
)

echo.
echo 🚀 Starting React development server...
echo 📱 Frontend will be available at: http://localhost:3000
echo.
echo Press Ctrl+C to stop the server
echo.

npm start
