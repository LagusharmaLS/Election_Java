#!/bin/bash

echo "🔧 Compiling Election Seat Allocation Backend..."

# Compile all Java files
javac -cp src/main/java src/main/java/com/election/*.java src/main/java/com/election/*/*.java

if [ $? -eq 0 ]; then
    echo "✅ Compilation successful!"
    echo "🚀 Starting server on http://localhost:8080"
    echo "📱 Frontend should be available at http://localhost:3000"
    echo ""
    echo "Press Ctrl+C to stop the server"
    echo ""
    
    # Run the server
    java -cp src/main/java com.election.ElectionWebApp
else
    echo "❌ Compilation failed!"
    exit 1
fi 