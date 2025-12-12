# 🚀 Installation Guide - Election Seat Allocation System

This guide will help you install and run the Java-based Election Seat Allocation System.

## 📋 Prerequisites

### Required Software
- **Java 11 or higher** (OpenJDK or Oracle JDK)
- **Maven 3.6 or higher** (for building and running)
- **JavaFX SDK** (included with Maven dependencies)

### Checking Your System

#### 1. Check Java Version
```bash
java -version
```
You should see Java 11 or higher.

#### 2. Check Maven Version
```bash
mvn -version
```
You should see Maven 3.6 or higher.

## 🔧 Installation Steps

### Option 1: Using Maven (Recommended)

#### Step 1: Clone or Download the Project
```bash
# If using git
git clone <repository-url>
cd election-seat-allocation

# Or download and extract the ZIP file
```

#### Step 2: Build and Run
```bash
# Clean and compile
mvn clean compile

# Run the JavaFX application
mvn javafx:run
```

### Option 2: Using Provided Scripts

#### On macOS/Linux:
```bash
# Make scripts executable
chmod +x *.sh

# Run the JavaFX application
./run-javafx.sh
```

#### On Windows:
```bash
# Run the JavaFX application
run-javafx.bat
```

### Option 3: Build JAR and Run

#### Step 1: Build the JAR
```bash
mvn clean package
```

#### Step 2: Run the JAR
```bash
java -jar target/election-seat-allocation-1.0.0.jar
```

## 🛠️ Troubleshooting

### Common Issues

#### 1. "Maven not found" Error
**Problem**: `mvn: command not found`

**Solution**: Install Maven
```bash
# On macOS with Homebrew
brew install maven

# On Ubuntu/Debian
sudo apt-get install maven

# On Windows
# Download from https://maven.apache.org/download.cgi
```

#### 2. "JavaFX modules not found" Error
**Problem**: `Module javafx.controls not found`

**Solution**: This is normal - the Maven JavaFX plugin handles this automatically. Use:
```bash
mvn javafx:run
```

#### 3. "Java version too old" Error
**Problem**: Java 8 or lower detected

**Solution**: Install Java 11 or higher
```bash
# On macOS with Homebrew
brew install openjdk@11

# On Ubuntu/Debian
sudo apt-get install openjdk-11-jdk

# On Windows
# Download from https://adoptopenjdk.net/
```

#### 4. "Permission denied" Error
**Problem**: Scripts not executable

**Solution**: Make scripts executable
```bash
chmod +x *.sh
```

### Manual Compilation (Advanced)

If you prefer to compile manually without Maven:

#### Step 1: Download JavaFX SDK
1. Go to https://openjfx.io/
2. Download JavaFX SDK for your platform
3. Extract to a directory (e.g., `/opt/javafx-sdk-17`)

#### Step 2: Compile
```bash
# Set JavaFX path
export JAVAFX_PATH=/opt/javafx-sdk-17/lib

# Compile
javac -cp "$JAVAFX_PATH/*" -d target/classes src/main/java/com/election/*.java src/main/java/com/election/*/*.java
```

#### Step 3: Run
```bash
java --module-path $JAVAFX_PATH --add-modules javafx.controls,javafx.fxml -cp target/classes com.election.ElectionApp
```

## 🎯 Quick Start After Installation

1. **Launch the Application**
   ```bash
   mvn javafx:run
   ```

2. **Create a District**
   - Enter district name (e.g., "Sample District")
   - Enter total seats (e.g., 5)
   - Click "Create District"

3. **Add Parties**
   - Enter party name (e.g., "Party A")
   - Enter vote count (e.g., 45000)
   - Click "Add Party"
   - Repeat for more parties

4. **Calculate Results**
   - Click "Calculate Allocation"
   - View detailed results in the results area

## 📱 System Requirements

### Minimum Requirements
- **OS**: Windows 10, macOS 10.14, or Linux (Ubuntu 18.04+)
- **RAM**: 4GB
- **Storage**: 100MB free space
- **Java**: 11 or higher
- **Display**: 1024x768 resolution

### Recommended Requirements
- **OS**: Windows 11, macOS 12, or Linux (Ubuntu 20.04+)
- **RAM**: 8GB
- **Storage**: 500MB free space
- **Java**: 17 or higher
- **Display**: 1920x1080 resolution

## 🔍 Verification

After installation, verify everything works:

1. **Check Java Version**
   ```bash
   java -version
   ```

2. **Check Maven Version**
   ```bash
   mvn -version
   ```

3. **Test Application**
   ```bash
   mvn javafx:run
   ```

4. **Expected Behavior**
   - Application window opens
   - Modern UI with cards and forms
   - No error messages in console
   - All buttons and fields are responsive

## 📞 Support

If you encounter issues:

1. **Check the logs** in the terminal/console
2. **Verify prerequisites** are installed correctly
3. **Try the troubleshooting steps** above
4. **Check system requirements** match your setup

### Common Error Messages

| Error | Solution |
|-------|----------|
| `mvn: command not found` | Install Maven |
| `java: command not found` | Install Java 11+ |
| `Module javafx.controls not found` | Use `mvn javafx:run` |
| `Permission denied` | Run `chmod +x *.sh` |
| `Port already in use` | Close other applications using the port |

---

**Need help?** Check the troubleshooting section or create an issue in the repository. 