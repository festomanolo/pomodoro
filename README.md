<div align="center">

# 🍅 Focus Timer Pro

### *The Ultimate Pomodoro Productivity App*

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![PRs Welcome](https://img.shields.io/badge/PRs-welcome-brightgreen.svg)](CONTRIBUTING.md)

**A beautiful, feature-rich productivity timer built with Java Swing**

[Features](#-features) • [Screenshots](#-screenshots) • [Quick Start](#-quick-start) • [Installation](#-installation) • [Usage Guide](#-usage-guide) • [Code Structure](#-code-structure) • [Contributing](#-contributing)

---

</div>

## 📖 Table of Contents

- [Overview](#-overview)
- [Features](#-features)
- [Screenshots](#-screenshots)
- [Quick Start](#-quick-start)
- [Detailed Installation](#-installation)
- [Usage Guide](#-usage-guide)
- [Code Architecture](#-code-architecture)
- [Class Documentation](#-class-documentation)
- [How It Works](#-how-it-works)
- [Learning Resources](#-learning-resources)
- [Contributing](#-contributing)
- [License](#-license)

---

## 🌟 Overview

**Focus Timer Pro** is a modern Pomodoro technique application that helps you:
- ⏱️ Manage time using proven productivity methods
- 📝 Track tasks with custom timer durations
- 📊 Monitor your daily productivity statistics
- 🎨 Enjoy a beautiful dark-mode interface

Built as an educational project demonstrating **Object-Oriented Programming (OOP)** principles in Java, this app is perfect for:
- 🎓 Students learning Java and GUI development
- 💼 Professionals seeking a customizable focus timer
- 👨‍💻 Developers studying clean code architecture


---

## ✨ Features

### 🎯 Core Timer Features
- **Pomodoro Technique**: 25-minute work sessions with 5-minute breaks
- **Long Breaks**: Automatic 15-minute break after every 4 pomodoros
- **Full Timer Control**: Start, pause, resume, reset, and skip functionality
- **Visual Progress Bar**: See session completion at a glance
- **Session Counter**: Track total pomodoros completed today

### 📋 Task Management
- **Task List**: Create unlimited tasks with descriptions
- **Pomodoro Estimates**: Set how many sessions each task requires
- **Custom Timers**: Set custom durations (1-120 min) per task
- **Active Task Tracking**: See which task you're currently working on
- **Progress Tracking**: Monitor completed vs estimated pomodoros
- **Task Completion**: Mark tasks complete automatically
- **Bulk Actions**: Clear all completed tasks at once

### 🎨 User Interface
- **Modern Dark Theme**: Easy on the eyes during long work sessions
- **Dual-Panel Layout**: Timer controls and task list side-by-side
- **Color-Coded Status**: Green for work, red for breaks
- **Custom Timer Indicator**: Visual badge for tasks with custom durations
- **Smooth Interactions**: Hover effects and visual feedback

### 📊 Statistics & Insights
- **Daily Dashboard**: View completed tasks and total focus time
- **Real-time Updates**: See stats update as you work
- **Focus Time Calculator**: Automatic calculation of productive minutes

### 🔔 Notifications
- **Audio Alerts**: System beep when sessions complete
- **Visual Notifications**: Popup dialogs with friendly messages
- **Context-Aware Messages**: Different messages for work/break transitions


---

## 📸 Screenshots

### Main Interface
```
┌─────────────────────────────────────────────────────────────────┐
│  ⏱️ FOCUS TIMER PRO          │         📝 TASKS        [+ ADD]  │
├─────────────────────────────┼─────────────────────────────────┤
│                             │                                  │
│  CURRENT TASK               │  ○ Write documentation [0/2 🍅]  │
│  Write documentation        │  ○ Fix bug #123 [1/3 🍅] ⏱️15min│
│                             │  ✓ Code review [2/2 🍅]          │
│  ┌───────────────────────┐  │  ○ Deep work session [0/4 🍅]   │
│  │   WORK SESSION ⏱️15min│  │     ⏱️45min                      │
│  │                       │  │                                  │
│  │      24:43            │  │                                  │
│  │                       │  │                                  │
│  │  🍅 Today: 3 Pomodoros│  │                                  │
│  └───────────────────────┘  │                                  │
│                             │                                  │
│  [████████░░░░░░] 65%       │                                  │
│                             │                                  │
│  [  START  ] [RESET] [SKIP] │  [DELETE] [CLEAR DONE]          │
│                             │                                  │
│  📊 DAILY STATS             │                                  │
│  Tasks: 1/4 completed       │                                  │
│  Focus time: 75 minutes     │                                  │
└─────────────────────────────┴─────────────────────────────────┘
```


---

## 🚀 Quick Start

**Get started in 3 easy steps:**

```bash
# 1. Compile the Java files
javac *.java

# 2. Run the application
java PomodoroGUI

# 3. Start being productive! 🎉
```

**That's it!** The app will launch and you're ready to go.

---

## 💻 Installation

### Prerequisites

You need Java Development Kit (JDK) installed on your computer.

#### Check if you have Java:
```bash
java -version
```

You should see something like:
```
java version "17.0.1" 2021-10-19 LTS
```

If you don't have Java installed, download it from:
- **Oracle JDK**: https://www.oracle.com/java/technologies/downloads/
- **OpenJDK**: https://adoptium.net/

**Minimum Required:** Java 8 or higher  
**Recommended:** Java 17 or higher


### Step-by-Step Installation

#### 📥 Method 1: Clone from GitHub (Recommended)

```bash
# Clone the repository
git clone https://github.com/YOUR_USERNAME/focus-timer-pro.git

# Navigate to the project directory
cd focus-timer-pro

# Compile all Java files
javac *.java

# Run the application
java PomodoroGUI
```

#### 📦 Method 2: Download ZIP

1. Click the green **"Code"** button at the top of this page
2. Select **"Download ZIP"**
3. Extract the ZIP file to your preferred location
4. Open Terminal (Mac/Linux) or Command Prompt (Windows)
5. Navigate to the extracted folder:
   ```bash
   cd path/to/focus-timer-pro
   ```
6. Compile and run:
   ```bash
   javac *.java
   java PomodoroGUI
   ```

#### 🖥️ Platform-Specific Scripts

**For macOS/Linux:**
```bash
# Make the script executable
chmod +x compile.sh

# Run the script (compiles and launches)
./compile.sh
```

**For Windows:**
```cmd
# Simply double-click compile.bat
# Or run from Command Prompt:
compile.bat
```


---

## 📚 Usage Guide

### Getting Started with Focus Timer Pro

#### 1️⃣ Adding Your First Task

1. Click the **"+ ADD"** button in the Tasks panel (right side)
2. A dialog will appear with the following fields:

   **Task Description:**  
   Enter what you want to work on (e.g., "Write project proposal")

   **Estimated Pomodoros:**  
   How many 25-minute sessions will this take? (e.g., 3)

   **Custom Timer (Optional):**  
   ☑️ Check this box if you want a different duration  
   Then set minutes (e.g., 45 for deep work, 15 for quick tasks)

3. Click **"ADD TASK"**
4. Your task appears in the list!

#### 2️⃣ Starting a Work Session

1. **Double-click** any task to make it your active task
2. The task name appears under "CURRENT TASK"
3. If the task has a custom timer, you'll see: `WORK SESSION ⏱️45min`
4. Click the **"START"** button
5. The timer begins counting down
6. Focus on your work! 🎯

#### 3️⃣ During a Session

**Pause:** Need a quick break? Click **"PAUSE"** (timer stops)  
**Resume:** Click **"RESUME"** to continue where you left off  
**Reset:** Start the current session over with **"RESET"**  
**Skip:** Jump to the next phase (work→break or break→work) with **"SKIP"**


#### 4️⃣ When a Session Completes

**After Work Session:**
- 🔔 You'll hear a beep
- 💬 A popup says "Great work! Time for a break!"
- ✅ The pomodoro count for your active task increases
- 🍅 Your daily pomodoro total increases
- ⏸️ Timer automatically switches to break mode

**After Break:**
- 🔔 Another beep
- 💬 Popup says "Break time is over! Ready to focus?"
- ▶️ Timer resets to work mode
- You can start the next session

**Long Breaks:**  
Every 4 completed pomodoros, you get a 15-minute break instead of 5!

#### 5️⃣ Managing Tasks

**Switch Active Task:**  
Double-click any other task in the list

**Delete a Task:**  
1. Click the task to select it
2. Click **"DELETE"**

**Clear Completed Tasks:**  
Click **"CLEAR DONE"** to remove all tasks marked as complete

**Task Symbols:**
- `○` = Task in progress
- `✓` = Task completed
- `🍅` = Pomodoro icon
- `⏱️XXmin` = Custom timer indicator
- **Green text** = Currently active task


#### 6️⃣ Understanding the Interface

**Left Panel (Timer Section):**
```
┌─────────────────────────┐
│ ⏱️ FOCUS TIMER PRO     │  ← App title
├─────────────────────────┤
│ CURRENT TASK            │
│ Write documentation     │  ← Your active task
├─────────────────────────┤
│   WORK SESSION ⏱️15min  │  ← Current phase + custom timer
│                         │
│       24:43             │  ← Time remaining
│                         │
│  🍅 Today: 3 Pomodoros  │  ← Daily count
├─────────────────────────┤
│ [████████░░] 65%        │  ← Progress bar
├─────────────────────────┤
│ [START] [RESET] [SKIP]  │  ← Controls
├─────────────────────────┤
│ 📊 DAILY STATS          │
│ Tasks: 1/4 completed    │  ← Statistics
│ Focus time: 75 minutes  │
└─────────────────────────┘
```

**Right Panel (Task Section):**
```
┌──────────────────────────┐
│ 📝 TASKS      [+ ADD]    │  ← Add new tasks
├──────────────────────────┤
│                          │
│ ○ Task 1 [1/3 🍅]        │  ← In progress
│ ✓ Task 2 [2/2 🍅]        │  ← Completed
│ ○ Task 3 [0/5 🍅] ⏱️45min│  ← Custom timer
│                          │
├──────────────────────────┤
│ [DELETE] [CLEAR DONE]    │  ← Task actions
└──────────────────────────┘
```


---

## 🏗️ Code Architecture

This project follows **Object-Oriented Programming (OOP)** principles with clear separation of concerns.

### Project Structure

```
focus-timer-pro/
│
├── 📄 PomodoroGUI.java        # Main application & user interface
├── 📄 PomodoroTimer.java      # Timer logic & state management
├── 📄 Task.java               # Task data model
├── 📄 TaskManager.java        # Task collection management
│
├── 🔧 compile.sh              # Unix/Mac build script
├── 🔧 compile.bat             # Windows build script
└── 📖 README.md               # This file!
```

### Architecture Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                                                             │
│                     PomodoroGUI.java                        │
│                   (View / Controller)                       │
│                                                             │
│  • Creates and manages all UI components                   │
│  • Handles user interactions (button clicks, etc.)         │
│  • Updates display based on model state                    │
│  • Contains the main() method (entry point)                │
│                                                             │
└─────────────────┬──────────────────────┬───────────────────┘
                  │                      │
                  ▼                      ▼
    ┌─────────────────────┐   ┌──────────────────────┐
    │ PomodoroTimer.java  │   │  TaskManager.java    │
    │      (Model)        │   │      (Model)         │
    ├─────────────────────┤   ├──────────────────────┤
    │ • Timer logic       │   │ • Manages Task list  │
    │ • State machine     │   │ • Active task        │
    │ • Time calculations │   │ • Task operations    │
    │ • Custom durations  │   │ • Statistics         │
    └─────────────────────┘   └──────────┬───────────┘
                                          │
                                          ▼
                               ┌──────────────────────┐
                               │     Task.java        │
                               │      (Model)         │
                               ├──────────────────────┤
                               │ • Task data          │
                               │ • Completion status  │
                               │ • Pomodoro count     │
                               │ • Custom timer value │
                               └──────────────────────┘
```


### Design Patterns Used

**1. Model-View-Controller (MVC)**
- **Model**: `PomodoroTimer`, `Task`, `TaskManager` (business logic & data)
- **View**: GUI components in `PomodoroGUI` (what user sees)
- **Controller**: Event handlers in `PomodoroGUI` (user interaction logic)

**2. State Pattern**
- Timer uses enum-based state machine: `READY → RUNNING → PAUSED → BREAK`
- Clean state transitions prevent invalid operations

**3. Observer Pattern**
- Swing Timer observes time passage and updates UI
- Task list observes task changes via `DefaultListModel`

**4. Singleton Behavior**
- Only one timer and task manager instance per application
- Ensures consistent state across the UI

---

## 📚 Class Documentation

### 1. `PomodoroGUI.java` - The User Interface

**Purpose:** Creates and manages the entire graphical interface

**Key Responsibilities:**
- 🎨 Builds all visual components (buttons, labels, panels)
- 👆 Handles user interactions (clicks, double-clicks)
- 🔄 Updates display when timer/tasks change
- 🎨 Applies dark mode color scheme
- 🖼️ Manages layout and spacing

**Important Methods:**

```java
// Entry point - launches the application
public static void main(String[] args)

// Creates the timer display panel
private JPanel createTimerDisplayPanel()

// Creates the task list panel
private JPanel createTaskPanel()

// Shows dialog to add new task
private void showAddTaskDialog()

// Updates all UI elements
private void updateUI()
```


**What This Class Teaches:**
- ✅ GUI construction with Java Swing
- ✅ Event-driven programming
- ✅ Layout management (BoxLayout, BorderLayout, FlowLayout)
- ✅ Custom component styling
- ✅ Dialog creation
- ✅ List rendering with custom cell renderer

**Color Scheme Constants:**
```java
BACKGROUND_COLOR = #1C1C1E  // Main dark background
SURFACE_COLOR    = #2C2C2E  // Card/panel backgrounds
ACCENT_COLOR     = #0A84FF  // Blue for primary actions
SUCCESS_COLOR    = #30D158  // Green for work sessions
WARNING_COLOR    = #FF453A  // Red for breaks
PURPLE_ACCENT    = #BF5AF2  // Purple for task actions
```

---

### 2. `PomodoroTimer.java` - The Timer Engine

**Purpose:** Manages all timer logic and state

**Key Responsibilities:**
- ⏱️ Tracks remaining time
- 🔄 Manages timer state (ready, running, paused, break)
- 📊 Counts completed pomodoros
- ⚙️ Handles custom work durations
- 🔀 Switches between work and break sessions

**Timer States (Enum):**
```java
READY   → Timer is set but not started
RUNNING → Timer is actively counting down
PAUSED  → Timer is temporarily stopped
BREAK   → Currently in break mode
```


**Important Methods:**

```java
// Start or resume the timer
public void start()

// Pause the timer
public void pause()

// Reset to initial state
public void reset()

// Decrement timer by 1 second, returns true if completed
public boolean tick()

// Set custom work duration (0 = default 25 min)
public void setCustomWorkDuration(int minutes)

// Format time as MM:SS string
public String getFormattedTime()

// Get completion percentage (0.0 to 1.0)
public double getProgress()
```

**Time Constants:**
```java
WORK_DURATION  = 25 * 60  // 1500 seconds (25 minutes)
SHORT_BREAK    = 5 * 60   // 300 seconds (5 minutes)
LONG_BREAK     = 15 * 60  // 900 seconds (15 minutes)
```

**What This Class Teaches:**
- ✅ State management with enums
- ✅ Time calculations
- ✅ Encapsulation (private fields, public methods)
- ✅ Boolean return values for state changes
- ✅ Default parameter handling

---

### 3. `Task.java` - The Task Data Model

**Purpose:** Represents a single task with its properties

**Key Responsibilities:**
- 📝 Stores task description
- 🎯 Tracks estimated vs completed pomodoros
- ✅ Manages completion status
- ⏱️ Stores custom timer duration (if any)
- 📊 Calculates progress percentage


**Important Fields:**

```java
private String description;           // Task name
private int estimatedPomodoros;       // How many sessions needed
private int completedPomodoros;       // How many done so far
private boolean completed;            // Is task finished?
private long createdTime;             // When task was created
private int customTimerMinutes;       // Custom duration (0 = default)
```

**Important Methods:**

```java
// Increment completed pomodoros
public void incrementPomodoros()

// Check if task has custom timer
public boolean hasCustomTimer()

// Get progress as percentage (0-100)
public int getProgressPercentage()

// Format task for display
public String toString()
```

**Constructors:**

```java
// Default: uses standard 25-minute timer
Task(String description, int estimatedPomodoros)

// Custom: uses specified timer duration
Task(String description, int estimatedPomodoros, int customTimerMinutes)
```

**What This Class Teaches:**
- ✅ Data encapsulation
- ✅ Constructor overloading
- ✅ Getters and setters
- ✅ toString() method override
- ✅ Calculated properties


---

### 4. `TaskManager.java` - The Task Collection Manager

**Purpose:** Manages the collection of all tasks

**Key Responsibilities:**
- 📋 Maintains list of all tasks
- 🎯 Tracks which task is currently active
- ➕ Adds new tasks
- ❌ Removes tasks
- 🧹 Clears completed tasks
- 📊 Calculates statistics

**Important Fields:**

```java
private List<Task> tasks;      // ArrayList of all tasks
private Task activeTask;       // Currently focused task
```

**Important Methods:**

```java
// Add a new task
public void addTask(Task task)

// Remove task at index
public void removeTask(int index)

// Set task at index as active
public void setActiveTask(int index)

// Increment pomodoros for active task
public void incrementActiveTaskPomodoros()

// Get all tasks (returns copy for safety)
public List<Task> getAllTasks()

// Count completed tasks
public int getCompletedTaskCount()

// Remove all completed tasks
public void clearCompletedTasks()
```

**What This Class Teaches:**
- ✅ Collection management (ArrayList)
- ✅ List operations (add, remove, iterate)
- ✅ Reference management
- ✅ Defensive copying
- ✅ Stream operations (Java 8+)


---

## 🔍 How It Works

### The Application Lifecycle

```
┌─────────────────────────────────────────────────────────────┐
│ 1. APPLICATION STARTS                                       │
│    └─ main() method in PomodoroGUI.java runs               │
│       └─ Creates new PomodoroGUI instance                   │
│          └─ Constructor initializes:                        │
│             • PomodoroTimer (default 25:00)                 │
│             • TaskManager (empty task list)                 │
│             • All GUI components                            │
│             • Swing Timer (ticks every 1 second)            │
└─────────────────────────────────────────────────────────────┘
                            ▼
┌─────────────────────────────────────────────────────────────┐
│ 2. USER ADDS A TASK                                         │
│    └─ Clicks "+ ADD" button                                 │
│       └─ Dialog opens with form fields                      │
│          └─ User fills: description, pomodoros, timer       │
│             └─ Clicks "ADD TASK"                            │
│                └─ New Task object created                   │
│                   └─ TaskManager.addTask(task) called       │
│                      └─ Task added to list                  │
│                         └─ UI updates to show new task      │
└─────────────────────────────────────────────────────────────┘
                            ▼
┌─────────────────────────────────────────────────────────────┐
│ 3. USER SELECTS ACTIVE TASK                                 │
│    └─ Double-clicks task in list                            │
│       └─ TaskManager.setActiveTask(index) called            │
│          └─ Active task updated                             │
│             └─ If task has custom timer:                    │
│                └─ PomodoroTimer.setCustomWorkDuration()     │
│                   └─ Timer duration changes                 │
│                      └─ UI shows custom duration badge      │
└─────────────────────────────────────────────────────────────┘

                            ▼
┌─────────────────────────────────────────────────────────────┐
│ 4. USER STARTS TIMER                                        │
│    └─ Clicks "START" button                                 │
│       └─ handleStartPause() method called                   │
│          └─ Applies active task's custom timer (if any)     │
│             └─ PomodoroTimer.start() changes state          │
│                └─ Swing Timer starts ticking                │
│                   └─ Every 1 second:                        │
│                      • PomodoroTimer.tick() decrements time │
│                      • updateUI() refreshes display         │
│                      • Progress bar updates                 │
└─────────────────────────────────────────────────────────────┘
                            ▼
┌─────────────────────────────────────────────────────────────┐
│ 5. TIMER COMPLETES                                          │
│    └─ tick() returns true when time hits 0:00              │
│       └─ If work session just finished:                     │
│          • TaskManager.incrementActiveTaskPomodoros()       │
│          • Task completion count increases                  │
│          • Check if task is now complete (reached estimate) │
│          • Daily pomodoro count increases                   │
│          • Timer switches to BREAK mode                     │
│          • Every 4th: LONG_BREAK (15 min)                   │
│          • Otherwise: SHORT_BREAK (5 min)                   │
│       └─ If break just finished:                            │
│          • Timer switches back to WORK mode                 │
│          • Uses custom duration if active task has one      │
│       └─ Notification:                                      │
│          • System beep plays (Toolkit.beep())               │
│          • JOptionPane dialog shows message                 │
│       └─ Timer state → READY                                │
│          └─ User can start next session                     │
└─────────────────────────────────────────────────────────────┘

```

### Key Interactions Explained

#### 🔄 Timer State Machine

```
                    start()
    READY ─────────────────────► RUNNING
      ▲                             │
      │                             │ pause()
      │ reset()                     ▼
      │                          PAUSED
      │                             │
      │ tick() returns true         │ start()
      │ (time = 0)                  │
      └─────────────────────────────┘
```

#### 🎯 Task Selection Flow

```
User double-clicks task
        │
        ▼
TaskManager.setActiveTask(index)
        │
        ▼
Check if task has custom timer
        │
        ├─ YES ─► PomodoroTimer.setCustomWorkDuration(minutes)
        │                   │
        │                   ▼
        │         Timer duration = custom value
        │
        └─ NO ──► PomodoroTimer.clearCustomDuration()
                            │
                            ▼
                  Timer duration = 25 min (default)
```


#### 🔗 Data Flow Between Classes

```
User clicks "Add Task"
        │
        ▼
PomodoroGUI.showAddTaskDialog()
        │
        ▼
User fills form & clicks "ADD TASK"
        │
        ▼
new Task(description, pomodoros, customTimer)
        │
        ▼
TaskManager.addTask(task)
        │
        ▼
PomodoroGUI.updateTaskList()
        │
        ▼
UI refreshes to show new task
```

---

## 🎓 Learning Resources

### What You'll Learn from This Project

#### 1. **Java Fundamentals**
- Classes and objects
- Constructors and methods
- Access modifiers (public, private)
- Data types and collections
- Enums and constants

#### 2. **Object-Oriented Programming**
- Encapsulation (hiding internal details)
- Abstraction (simplifying complexity)
- Separation of concerns (each class has one job)
- Model-View-Controller pattern


#### 3. **GUI Development**
- Java Swing components
- Layout managers (BoxLayout, BorderLayout, FlowLayout)
- Event handling (ActionListener, MouseListener)
- Custom rendering (ListCellRenderer)
- Dialog windows (JDialog)
- Threading (Swing Timer vs application logic)

#### 4. **Software Design**
- State machines
- Event-driven programming
- Callback functions
- Data binding
- Defensive programming

### Code Walkthrough for Beginners

#### Understanding `main()` Method

```java
public static void main(String[] args) {
    // This is where your app starts!
    
    // Step 1: Use system look and feel for native appearance
    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
    
    // Step 2: Launch on the Event Dispatch Thread (required for Swing)
    SwingUtilities.invokeLater(() -> {
        // Step 3: Create the GUI
        PomodoroGUI gui = new PomodoroGUI();
        
        // Step 4: Make it visible
        gui.setVisible(true);
    });
}
```


#### Understanding Event Handling

```java
// When user clicks a button, this code runs:
startButton.addActionListener(e -> {
    // 'e' is the event object (we don't use it here)
    // This arrow (→) is called a lambda expression
    // It's a short way to write a function
    
    handleStartPause();  // Call our method
});

// The method that handles the logic:
private void handleStartPause() {
    if (timer.getState() == TimerState.RUNNING) {
        // Timer is running, so pause it
        timer.pause();
        swingTimer.stop();
        startPauseButton.setText("RESUME");
    } else {
        // Timer is not running, so start it
        timer.start();
        swingTimer.start();
        startPauseButton.setText("PAUSE");
    }
    updateUI();  // Refresh the display
}
```

#### Understanding the Swing Timer

```java
// Create a timer that "ticks" every 1000 milliseconds (1 second)
swingTimer = new Timer(1000, e -> {
    // This code runs every second
    
    boolean completed = timer.tick();  // Decrement time
    
    if (completed) {
        // Timer hit 0:00!
        playNotificationSound();
        taskManager.incrementActiveTaskPomodoros();
    }
    
    updateUI();  // Refresh display every second
});
```


---

## 🐛 Troubleshooting

### Common Issues and Solutions

#### ❌ **"javac is not recognized"** or **"java: command not found"**

**Problem:** Java is not installed or not in your PATH

**Solution:**
1. Install Java JDK from https://adoptium.net/
2. Verify installation:
   ```bash
   java -version
   javac -version
   ```
3. If still not working, add Java to your PATH:
   - **Windows:** Search "Environment Variables" → Edit PATH → Add Java bin folder
   - **Mac:** Java installer usually handles this automatically
   - **Linux:** `sudo apt install default-jdk` (Ubuntu/Debian)

#### ❌ **GUI doesn't appear / Black screen**

**Problem:** Graphics driver or display issue

**Solution:**
- Update your graphics drivers
- Try running with software rendering:
  ```bash
  java -Dsun.java2d.opengl=false PomodoroGUI
  ```

#### ❌ **Compilation errors: "cannot find symbol"**

**Problem:** Files not in correct order or missing

**Solution:**
1. Make sure all 4 .java files are in the same directory
2. Compile in this order:
   ```bash
   javac Task.java
   javac TaskManager.java
   javac PomodoroTimer.java
   javac PomodoroGUI.java
   ```
3. Or just compile all at once:
   ```bash
   javac *.java
   ```


#### ❌ **Timer doesn't start / buttons don't work**

**Problem:** Event listeners not properly attached

**Solution:**
- Make sure you compiled the latest version
- Delete all .class files and recompile:
  ```bash
  rm *.class
  javac *.java
  java PomodoroGUI
  ```

#### ❌ **Custom timer doesn't apply**

**Problem:** Need to double-click task to activate custom timer

**Solution:**
- After creating a task with custom timer, **double-click** it to make it active
- The custom duration only applies when that task is the active task

---

## 🚀 Advanced Features & Customization

### Customizing the App

#### Change Default Timer Durations

In `PomodoroTimer.java`, modify these constants:

```java
public static final int WORK_DURATION = 25 * 60;  // Change 25 to desired minutes
public static final int SHORT_BREAK = 5 * 60;     // Change 5 to desired minutes
public static final int LONG_BREAK = 15 * 60;     // Change 15 to desired minutes
```

#### Change Color Scheme

In `PomodoroGUI.java`, modify the color constants:

```java
private static final Color BACKGROUND_COLOR = new Color(28, 28, 30);
private static final Color ACCENT_COLOR = new Color(10, 132, 255);
// RGB values: (Red, Green, Blue) from 0-255
```


#### Change Window Size

In `PomodoroGUI.java`, find the `initializeUI()` method:

```java
setSize(900, 650);  // Change width and height (in pixels)
```

#### Add Custom Notification Sound

Replace the system beep with a custom sound file:

```java
private void playNotificationSound() {
    try {
        // Load your .wav file
        AudioInputStream audioIn = AudioSystem.getAudioInputStream(
            new File("notification.wav"));
        Clip clip = AudioSystem.getClip();
        clip.open(audioIn);
        clip.start();
    } catch (Exception e) {
        Toolkit.getDefaultToolkit().beep();  // Fallback to system beep
    }
}
```

### Potential Enhancements

Want to take this project further? Here are ideas:

#### 🎯 Easy Additions
- [ ] Save tasks to file (use Java serialization or JSON)
- [ ] Load tasks on startup
- [ ] Add task categories/tags
- [ ] Color-code tasks by priority
- [ ] Add task notes/descriptions

#### 🔥 Medium Difficulty
- [ ] Export daily/weekly reports as CSV
- [ ] Add charts/graphs for statistics
- [ ] Implement task drag-and-drop reordering
- [ ] Add keyboard shortcuts (Ctrl+N for new task, Space to start/pause)
- [ ] System tray integration (minimize to tray)


#### 💪 Advanced Features
- [ ] Database integration (SQLite)
- [ ] Multi-user support with profiles
- [ ] Cloud sync (Google Drive, Dropbox)
- [ ] Mobile companion app
- [ ] Pomodoro history/calendar view
- [ ] Integration with calendar apps (Google Calendar, Outlook)
- [ ] AI-powered task estimation
- [ ] Team/collaborative features

---

## 🤝 Contributing

Contributions are welcome! Here's how you can help:

### Reporting Bugs

1. Check if the bug is already reported in [Issues](https://github.com/YOUR_USERNAME/focus-timer-pro/issues)
2. If not, create a new issue with:
   - Clear title describing the problem
   - Steps to reproduce
   - Expected vs actual behavior
   - Your Java version and operating system
   - Screenshots if applicable

### Suggesting Features

1. Open a new issue with the label "enhancement"
2. Describe the feature and why it would be useful
3. Include mockups or examples if possible

### Submitting Code

1. Fork the repository
2. Create a new branch: `git checkout -b feature/your-feature-name`
3. Make your changes
4. Test thoroughly
5. Commit: `git commit -m "Add: brief description"`
6. Push: `git push origin feature/your-feature-name`
7. Open a Pull Request with a clear description


### Code Style Guidelines

- Use **4 spaces** for indentation (no tabs)
- Follow Java naming conventions:
  - Classes: `PascalCase`
  - Methods/variables: `camelCase`
  - Constants: `UPPER_SNAKE_CASE`
- Add JavaDoc comments for public methods
- Keep methods under 50 lines when possible
- Use meaningful variable names

---

## 📝 License

This project is licensed under the **MIT License** - see below for details:

```
MIT License

Copyright (c) 2024 Focus Timer Pro

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```


---

## 📊 Project Statistics

- **Total Lines of Code:** ~1,200
- **Number of Classes:** 4
- **Java Version:** 8+ (tested on Java 17)
- **External Dependencies:** None (pure Java Swing)
- **Platforms:** Windows, macOS, Linux

---

## 🙏 Acknowledgments

- **Pomodoro Technique** developed by Francesco Cirillo
- **Color Scheme** inspired by macOS Big Sur design language
- **Icons** emoji-based for universal compatibility
- Built with ☕ and lots of focus time!

---

## 📞 Contact & Support

**Project Repository:** https://github.com/YOUR_USERNAME/focus-timer-pro

**Found this helpful?** Give it a ⭐ star on GitHub!

**Questions or feedback?** Open an issue or discussion on GitHub

---

## 🎯 Quick Reference Card

### Keyboard & Mouse Actions
| Action | What It Does |
|--------|--------------|
| Click **"+ ADD"** | Create new task |
| Double-click task | Set as active task |
| Click **"START"** | Begin timer |
| Click **"PAUSE"** | Pause timer |
| Click **"RESET"** | Restart current session |
| Click **"SKIP"** | Jump to next phase |
| Click **"DELETE"** | Remove selected task |
| Click **"CLEAR DONE"** | Remove all completed tasks |


### Timer Durations
| Session Type | Duration |
|--------------|----------|
| Work (default) | 25 minutes |
| Short Break | 5 minutes |
| Long Break | 15 minutes (every 4th break) |
| Custom Work | 1-120 minutes (per task) |

### Visual Indicators
| Symbol | Meaning |
|--------|---------|
| 🍅 | Pomodoro/session count |
| ⏱️XXmin | Custom timer duration |
| ○ | Task in progress |
| ✓ | Task completed |
| **Green text** | Active/current task |
| **Red status** | Break time |
| **Green status** | Work session |

---

<div align="center">

## ⭐ Star This Project

If you found this helpful, please give it a star! It helps others discover the project.

[![GitHub stars](https://img.shields.io/github/stars/YOUR_USERNAME/focus-timer-pro?style=social)](https://github.com/YOUR_USERNAME/focus-timer-pro/stargazers)

---

**Happy Focusing! 🍅⏱️✨**

*Made with Java, Swing, and the Pomodoro Technique*

</div>
