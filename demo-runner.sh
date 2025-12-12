#!/bin/bash

# Demo Runner for Election Seat Allocation System
# This script provides a simple way to test the application functionality

echo "🗳️ Election Seat Allocation System - Demo Runner"
echo "=================================================="
echo ""

# Check if Java is available
if ! command -v java &> /dev/null; then
    echo "❌ Error: Java is not installed or not in PATH"
    echo "Please install Java 11 or higher and try again"
    exit 1
fi

echo "✅ Java found: $(java -version 2>&1 | head -1)"
echo ""

# Check if compiled classes exist
if [ ! -d "target/classes" ]; then
    echo "⚠️  Warning: Compiled classes not found in target/classes"
    echo "This means the application hasn't been compiled yet."
    echo ""
    echo "To compile and run the application, you need:"
    echo "1. Maven installed (mvn command)"
    echo "2. Run: mvn clean compile"
    echo "3. Run: mvn javafx:run"
    echo ""
    echo "Alternatively, you can:"
    echo "1. Install Maven: brew install maven (macOS) or apt-get install maven (Ubuntu)"
    echo "2. Use the provided scripts: ./run-javafx.sh"
    echo ""
    exit 1
fi

echo "✅ Compiled classes found in target/classes"
echo ""

# Show demo instructions
echo "📋 Demo Instructions:"
echo "====================="
echo ""
echo "When the application opens:"
echo ""
echo "1. 🏛️  Create a District:"
echo "   - Enter 'Sample District' as district name"
echo "   - Enter '5' as total seats"
echo "   - Click 'Create District'"
echo ""
echo "2. 🏛️  Add Parties:"
echo "   - Party A: 45000 votes"
echo "   - Party B: 35000 votes"
echo "   - Party C: 20000 votes"
echo "   - Party D: 3000 votes (will be disqualified)"
echo ""
echo "3. 📊 Calculate Results:"
echo "   - Click 'Calculate Allocation'"
echo "   - View detailed results in the results area"
echo ""
echo "4. 🎯 Expected Results:"
echo "   - Party A: 2 seats (including bonus seat)"
echo "   - Party B: 2 seats"
echo "   - Party C: 1 seat"
echo "   - Party D: 0 seats (below 5% threshold)"
echo ""

# Check if we can run with JavaFX
echo "🔍 Checking JavaFX availability..."
if java --module-path /Library/Java/JavaVirtualMachines/openjdk-11.jdk/Contents/Home/lib --add-modules javafx.controls,javafx.fxml -cp target/classes com.election.ElectionApp 2>/dev/null; then
    echo "✅ JavaFX found - running application..."
    java --module-path /Library/Java/JavaVirtualMachines/openjdk-11.jdk/Contents/Home/lib --add-modules javafx.controls,javafx.fxml -cp target/classes com.election.ElectionApp
else
    echo "❌ JavaFX not found in standard Java installation"
    echo ""
    echo "To run the application, you need:"
    echo ""
    echo "Option 1: Install Maven (Recommended)"
    echo "  brew install maven  # macOS"
    echo "  sudo apt-get install maven  # Ubuntu"
    echo "  mvn javafx:run"
    echo ""
    echo "Option 2: Download JavaFX SDK"
    echo "  1. Go to https://openjfx.io/"
    echo "  2. Download JavaFX SDK for your platform"
    echo "  3. Extract and set JAVAFX_PATH environment variable"
    echo ""
    echo "Option 3: Use the provided scripts"
    echo "  ./run-javafx.sh  # macOS/Linux"
    echo "  run-javafx.bat   # Windows"
    echo ""
fi

echo ""
echo "📚 For more information, see:"
echo "  - README.md (comprehensive guide)"
echo "  - INSTALLATION.md (installation instructions)"
echo "  - pom.xml (project configuration)"
echo "" 