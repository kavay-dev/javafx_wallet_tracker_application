# SmartWallet: AI-Enhanced Budget Guardian

A professional JavaFX desktop application for personal expense management and budget tracking with an interactive "Virtual Guardian" feature.

## Features

### Core Features
✓ **Expense Management** - Add, track, and manage personal expenses  
✓ **Category Organization** - Organize expenses by predefined categories  
✓ **Budget Tracking** - Monitor spending against a budget limit  
✓ **Virtual Guardian** - Smart visual feedback on spending habits  
✓ **Data Persistence** - Save and load expenses from file storage  

### Advanced Features
✓ **Real-time Calculations** - Automatic total spending computation  
✓ **Input Validation** - Comprehensive error handling and user alerts  
✓ **Export Reports** - Generate summary reports in text format  
✓ **Keyboard Shortcuts** - Press Enter to quickly add expenses  
✓ **Dark Theme UI** - Professional dark mode with color-coded feedback  

## Project Architecture

```
java_proj/
├── src/
│   ├── Main.java                    # Application entry point
│   ├── Expense.java                 # Expense model class
│   ├── DashboardController.java     # Core logic and UI management
│   └── DataHandler.java             # File I/O operations
├── data/
│   ├── expenses.txt                 # Persisted expense data
│   └── summary.txt                  # Generated reports
└── README.md
```

## Components Overview

### Main.java
- **Purpose**: Application entry point and stage initialization
- **Responsibilities**: 
  - Creates JavaFX Stage and Scene
  - Initializes BorderPane layout
  - Applies global CSS styling
  - Manages window properties

### Expense.java
- **Purpose**: Data model for expense entries
- **Properties**: name, amount, category
- **Methods**: Getters, setters, toString()

### DashboardController.java
- **Purpose**: Core application logic and UI coordination
- **Key Methods**:
  - `buildInputPanel()` - Creates left panel with input controls
  - `buildDisplayPanel()` - Creates center panel with expense history
  - `buildGuardianPanel()` - Creates guardian visualization panel
  - `createAddExpenseHandler()` - Handles expense addition with validation
  - `updateGuardian()` - Updates guardian message and progress bar color
  - Event handling for all buttons and keyboard shortcuts

### DataHandler.java
- **Purpose**: File I/O operations for data persistence
- **Methods**:
  - `saveExpenses()` - Save current expenses to file
  - `loadExpenses()` - Load expenses from file on startup
  - `exportReport()` - Generate formatted summary report

## GUI Layout

```
┌─────────────────────────────────────────────────────────────────┐
│                        SmartWallet                              │
├──────────────────┬────────────────────────────────┬──────────────┤
│   INPUT PANEL    │       DISPLAY PANEL             │   GUARDIAN   │
│                  │                                │   PANEL      │
│ • Expense Name   │  Expense History               │   Status:    │
│ • Amount         │  ┌──────────────────────────┐  │   • Message  │
│ • Category       │  │ [Food] Coffee: $5.00     │  │   • Progress │
│ • Add Button     │  │ [Transport] Gas: $40.00  │  │     Bar      │
│ • Clear Button   │  │ [Other] Books: $25.00    │  │   • Color    │
│ • Export Button  │  └──────────────────────────┘  │   • Budget   │
│                  │                                │   Info       │
│                  │  Total Spending: $70.00        │              │
├──────────────────┴────────────────────────────────┴──────────────┤
└──────────────────────────────────────────────────────────────────┘
```

## GUI Styling

The application uses a professional dark theme with the following color scheme:

- **Background**: Dark gray (#1a1a1a, #1e1e1e, #2a2a2a)
- **Primary Accent**: Cyan (#00d4ff)
- **Success**: Green (#51cf66)
- **Warning/Caution**: Yellow (#ffd93d)
- **Alert**: Orange (#ff8c42)
- **Critical**: Red (#ff6b6b)

## Virtual Guardian System

The Guardian provides real-time feedback based on spending percentage:

| Spending % | Status | Message | Color |
|-----------|--------|---------|-------|
| < 50%     | Excellent | "You're doing great! Saving well!" | 🟢 Green |
| 50-80%    | Good | "Good spending pace. Watch your budget!" | 🟡 Yellow |
| 80-100%   | Warning | "Warning: Approaching limit!" | 🟠 Orange |
| > 100%    | Critical | "Budget Exceeded! Reduce spending!" | 🔴 Red |

## Event Handling

### Button Events
- **Add Expense**: Validates input, creates Expense object, updates total and guardian
- **Clear All**: Confirms action, resets all data and UI components
- **Export Report**: Saves expenses to file and generates formatted summary

### Keyboard Shortcuts
- **Enter Key**: Triggers "Add Expense" event when focus is on name or amount field

### Listener Events
- **Guardian Listener**: Automatically updates when total spending changes
- **ListView Observer**: Updates UI when expense list changes

## Data Persistence

### File Format (expenses.txt)
```
ExpenseName1|50.00|Food
ExpenseName2|25.50|Transport
ExpenseName3|100.00|Entertainment
```

### Report Format (summary.txt)
```
=== SmartWallet Budget Report ===
Generated: 2026-04-15 14:30:45
=================================

EXPENSE DETAILS:
---------------------------------
[Food] Coffee: $5.00
[Transport] Gas: $40.00
[Other] Books: $25.00

=================================
Total Expenses: $70.00
Budget Limit: $1000.00
Remaining: $930.00
Spending Percentage: 7.0%
Status: Excellent - Under 50% of budget
=================================
```

## How to Compile and Run

### Prerequisites
- Java 11 or higher
- JavaFX SDK (version 11+)

### Option 1: Using Command Line

1. **Download JavaFX SDK**
   - Download from: https://gluonhq.com/products/javafx/
   - Extract to a known location (e.g., `C:\javafx-sdk-21` or `/usr/local/javafx-sdk-21`)

2. **Compile the Application**
   ```bash
   cd d:\proj\java_proj\src
   javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls *.java
   ```

3. **Run the Application**
   ```bash
   java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls Main
   ```

### Option 2: Using IDE (IntelliJ IDEA / Eclipse)

**IntelliJ IDEA:**
1. File → New → Project from Existing Sources
2. Select `d:\proj\java_proj`
3. Add JavaFX SDK in: Project Settings → SDKs
4. Add JavaFX library: Project Settings → Libraries
5. Configure VM options: `--module-path /path/to/javafx-sdk/lib --add-modules javafx.controls`
6. Right-click Main.java → Run 'Main.main()'

**Eclipse:**
1. File → New → Java Project → Enter "java_proj"
2. Create src and data folders
3. Copy all .java files to src folder
4. Add JavaFX library: Project → Properties → Java Build Path → Add Library → javafx
5. Run as → Java Application (select Main)

### Option 3: Using build.bat (Windows)

```batch
cd d:\proj\java_proj
build.bat
```

## Usage Instructions

1. **Adding an Expense**
   - Enter expense name (e.g., "Coffee")
   - Enter amount (e.g., "5.50")
   - Select category from dropdown
   - Click "Add Expense" or press Enter
   - Validation alerts notify of any errors

2. **Tracking Budget Status**
   - Watch the Virtual Guardian panel on the right
   - Progress bar shows spending relative to budget
   - Color and message update automatically

3. **Viewing History**
   - Center panel displays all expenses in order added
   - Total spending is always visible below the list

4. **Clearing Data**
   - Click "Clear All" to reset all expenses
   - Confirmation dialog prevents accidental deletion

5. **Exporting Data**
   - Click "Export Report" to save:
     - Current session to expenses.txt
     - Formatted summary to summary.txt

## Validation and Error Handling

The application validates user input with clear error messages:
- ✗ Empty expense name → Alert: "Please enter an expense name!"
- ✗ Missing amount → Alert: "Please enter an amount!"
- ✗ Non-numeric amount → Alert: "Please enter a valid numeric amount!"
- ✗ Zero/negative amount → Alert: "Amount must be greater than 0!"

## Code Quality Features

✓ **Comprehensive Comments**: Every class, method, and complex logic is documented  
✓ **Modular Design**: Clear separation of concerns (Model, View, Controller, Data)  
✓ **Event-Driven Architecture**: Proper EventHandler implementations for all buttons  
✓ **GridPane Alignment**: Professional layout management using proper JavaFX containers  
✓ **Error Handling**: Try-catch blocks for file operations, input validation  
✓ **Professional Styling**: Consistent dark theme with color-coded feedback  

## Bonus Features Implemented

1. ✓ **Virtual Guardian System** - Dynamic response to spending patterns
2. ✓ **Keyboard Shortcuts** - Enter key support for quick expense entry
3. ✓ **Export Reports** - Formatted summary file generation
4. ✓ **Data Persistence** - Save and load functionality
5. ✓ **Real-time Updates** - Automatic UI refresh on data changes
6. ✓ **Professional Styling** - Dark theme with color-coded alerts
7. ✓ **Input Validation** - Comprehensive error checking
8. ✓ **Confirmation Dialogs** - Prevent accidental data loss

## Troubleshooting

**Issue**: "Module not found" or "cannot find symbol"
- **Solution**: Ensure all four .java files are in the same directory and compile together

**Issue**: "JavaFX modules not found"
- **Solution**: Add JavaFX SDK to module path: `--module-path /path/to/javafx-sdk/lib`

**Issue**: "GUI elements not displaying correctly"
- **Solution**: Update JavaFX SDK to version 11 or higher

**Issue**: "Cannot read/write files"
- **Solution**: Ensure 'data' folder exists in the application directory

## Author

SmartWallet Application - Created for budget management and personal finance tracking

## License

This project is provided as-is for educational and personal use.
