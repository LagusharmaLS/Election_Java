@echo off
echo 🚀 Starting Election Seat Allocation System
echo ==========================================

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo ❌ Java is not installed. Please install Java 11 or higher.
    pause
    exit /b 1
)

REM Check if Node.js is installed
node --version >nul 2>&1
if errorlevel 1 (
    echo ❌ Node.js is not installed. Please install Node.js 14 or higher.
    pause
    exit /b 1
)

REM Check if Maven is installed
mvn --version >nul 2>&1
if errorlevel 1 (
    echo ❌ Maven is not installed. Please install Maven 3.6 or higher.
    pause
    exit /b 1
)

echo ✅ Prerequisites check passed

REM Start backend in background
echo 🔧 Starting Java backend...
start /B mvn spring-boot:run > backend.log 2>&1

REM Wait for backend to start
echo ⏳ Waiting for backend to start...
timeout /t 10 /nobreak >nul

REM Check if backend is running
curl -s http://localhost:8080/api/districts >nul 2>&1
if errorlevel 1 (
    echo ❌ Backend failed to start. Check backend.log for details.
    pause
    exit /b 1
) else (
    echo ✅ Backend is running on http://localhost:8080
)

REM Install frontend dependencies if needed
if not exist "node_modules" (
    echo 📦 Installing frontend dependencies...
    npm install
)

REM Start frontend
echo 🌐 Starting React frontend...
start /B npm start

echo.
echo 🎉 Application is starting!
echo 📱 Frontend: http://localhost:3000
echo 🔧 Backend:  http://localhost:8080
echo.
echo Press any key to stop both servers
pause >nul

echo 🛑 Stopping servers...
taskkill /f /im java.exe >nul 2>&1
taskkill /f /im node.exe >nul 2>&1
echo ✅ Servers stopped
pause 