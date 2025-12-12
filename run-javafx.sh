#!/bin/bash

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "Error: Maven is not installed or not in PATH"
    echo "Please install Maven and try again"
    exit 1
fi

echo "Building and running JavaFX Election Application..."
echo ""

# Clean and compile the project
echo "Cleaning and compiling..."
mvn clean compile

# Check if compilation was successful
if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "Starting JavaFX Election Application..."
    echo ""
    
    # Run the JavaFX application using Maven
    mvn javafx:run
else
    echo "Compilation failed!"
    exit 1
fi 