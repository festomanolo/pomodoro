#!/bin/bash
# Compile and run script for Focus Timer Pro

echo "🔨 Compiling Focus Timer Pro..."
javac Task.java
javac TaskManager.java
javac PomodoroTimer.java
javac PomodoroGUI.java

if [ $? -eq 0 ]; then
    echo "✅ Compilation successful!"
    echo "🚀 Launching Focus Timer Pro..."
    java PomodoroGUI
else
    echo "❌ Compilation failed. Please check for errors."
    exit 1
fi
