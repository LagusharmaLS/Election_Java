@echo off
setlocal

REM Check if Maven is installed
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    echo Error: Maven is not installed or not in PATH
    echo Please install Maven and try again
    pause
    exit /b 1
)

echo Building and running JavaFX Election Application...
echo.

REM Clean and compile the project
echo Cleaning and compiling...
call mvn clean compile

REM Check if compilation was successful
if %errorlevel% equ 0 (
    echo Compilation successful!
    echo Starting JavaFX Election Application...
    echo.
    
    REM Run the JavaFX application using Maven
    call mvn javafx:run
) else (
    echo Compilation failed!
    pause
    exit /b 1
)

pause 