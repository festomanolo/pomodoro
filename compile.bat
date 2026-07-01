@echo off
REM Compile and run script for Focus Timer Pro (Windows)

echo Compiling Focus Timer Pro...
javac Task.java
javac TaskManager.java
javac PomodoroTimer.java
javac PomodoroGUI.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo Launching Focus Timer Pro...
    java PomodoroGUI
) else (
    echo Compilation failed. Please check for errors.
    exit /b 1
)
