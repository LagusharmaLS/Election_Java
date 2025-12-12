#!/bin/bash

# Compile the application
echo "Compiling the application..."
javac -cp src/main/java src/main/java/com/election/ElectionConsoleApp.java

# Check if compilation was successful
if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "Starting Election Seat Allocation System..."
    echo ""
    
    # Run the application
    java -cp src/main/java com.election.ElectionConsoleApp
else
    echo "Compilation failed!"
    exit 1
fi 