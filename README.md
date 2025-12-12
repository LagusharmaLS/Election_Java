# 🗳️ Election Seat Allocation System

A comprehensive Java application for calculating proportional representation using the D'Hondt method. This application provides a modern, user-friendly interface built with JavaFX for managing election districts, parties, and seat allocation calculations.

## ✨ Features

### 🏛️ District Management
- Create and manage election districts
- Set total number of seats per district
- Real-time validation and feedback

### 🏛️ Party Management
- Add multiple political parties to districts
- Input vote counts for each party
- Edit party information with double-click functionality
- Delete parties with confirmation dialogs
- Duplicate party name detection

### 📊 Seat Allocation
- **D'Hondt Method**: Implements the proportional representation algorithm
- **5% Threshold**: Automatic disqualification of parties below 5% of total votes
- **Bonus Seat**: Awarded to the party with the highest vote count
- **Real-time Calculations**: Instant seat allocation results

### 🎨 Modern UI
- **Responsive Design**: Adapts to different screen sizes
- **Card-based Layout**: Clean, organized interface
- **Real-time Updates**: Live party count and vote percentages
- **Status Indicators**: Clear feedback on application state
- **Professional Styling**: Modern gradients and shadows

## 🚀 Quick Start

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Installation & Running

#### Option 1: Using Maven (Recommended)
```bash
# Clone the repository
git clone <repository-url>
cd election-seat-allocation

# Compile and run
mvn clean javafx:run
```

#### Option 2: Using Scripts
```bash
# On macOS/Linux
./run-javafx.sh

# On Windows
run-javafx.bat
```

#### Option 3: Build and Run JAR
```bash
# Build the application
mvn clean package

# Run the JAR file
java -jar target/election-seat-allocation-1.0.0.jar
```

## 📖 How to Use

### 1. Create a District
1. Enter the district name in the "District Name" field
2. Enter the total number of seats in the "Total Seats" field
3. Click "Create District"

### 2. Add Parties
1. Enter the party name in the "Party Name" field
2. Enter the vote count in the "Vote Count" field
3. Click "Add Party"
4. Repeat for all parties in the district

### 3. Calculate Allocation
1. Click "Calculate Allocation" to process the D'Hondt method
2. View detailed results in the results area
3. Results include:
   - Qualified vs disqualified parties
   - Seat allocation per party
   - Vote percentages
   - Bonus seat allocation

### 4. Additional Features
- **Edit Parties**: Double-click any party in the table to edit
- **Delete Parties**: Right-click and select "Delete Party"
- **Clear All**: Reset the entire application
- **Real-time Updates**: See vote percentages and party counts update automatically

## 🔧 Technical Details

### Architecture
- **Frontend**: JavaFX with FXML and CSS styling
- **Backend**: Pure Java with service layer architecture
- **Algorithm**: D'Hondt proportional representation method

### Key Components

#### Models
- `District.java`: Represents an election district with parties and seats
- `Party.java`: Represents a political party with vote counts and seat allocation

#### Services
- `SeatAllocationService.java`: Implements the D'Hondt algorithm
- `ElectionRestController.java`: REST API for web integration

#### Controllers
- `MainController.java`: JavaFX controller for the main UI
- Handles user interactions and data validation

### D'Hondt Method Implementation
1. **Qualification Check**: Parties must receive at least 5% of total votes
2. **Vote Distribution**: Remaining votes distributed among qualified parties
3. **Seat Calculation**: Seats allocated based on vote-to-seat ratios
4. **Bonus Seat**: Highest-voted party receives any remaining seats

## 🎨 UI Features

### Modern Design
- **Gradient Backgrounds**: Professional color schemes
- **Card Layout**: Organized information sections
- **Responsive Tables**: Sortable and editable party data
- **Status Indicators**: Real-time application state feedback

### User Experience
- **Input Validation**: Real-time error checking
- **Confirmation Dialogs**: Safe deletion and clearing operations
- **Keyboard Shortcuts**: Efficient data entry
- **Visual Feedback**: Hover effects and transitions

## 📊 Sample Results

The application generates comprehensive reports including:

```
DISTRICT: Sample District (5 seats)
=====================================

QUALIFIED PARTIES (≥5% threshold):
- Party A: 45,000 votes (45.0%) → 2 seats
- Party B: 35,000 votes (35.0%) → 2 seats
- Party C: 20,000 votes (20.0%) → 1 seat

DISQUALIFIED PARTIES (<5% threshold):
- Party D: 3,000 votes (3.0%) → 0 seats

BONUS SEAT: Party A (highest vote count)

TOTAL VALID VOTES: 100,000
QUALIFIED VOTES: 100,000
DISQUALIFIED VOTES: 3,000
```

## 🛠️ Development

### Project Structure
```
src/
├── main/
│   ├── java/com/election/
│   │   ├── controller/     # JavaFX controllers
│   │   ├── model/         # Data models
│   │   ├── service/       # Business logic
│   │   └── ElectionApp.java
│   └── resources/
│       ├── fxml/          # UI layouts
│       ├── styles.css     # CSS styling
│       └── application.properties
└── test/                  # Unit tests
```

### Building from Source
```bash
# Compile
mvn compile

# Run tests
mvn test

# Package
mvn package

# Run with Maven
mvn javafx:run
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🙏 Acknowledgments

- **D'Hondt Method**: Victor D'Hondt's proportional representation algorithm
- **JavaFX**: Modern Java UI framework
- **Maven**: Build and dependency management

---

**Built with ❤️ using Java and JavaFX** # Election_Java
