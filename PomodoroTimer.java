/**
 * PomodoroTimer.java
 * Main model class that handles the timer logic and state management
 * for the Pomodoro technique (25 min work, 5 min break)
 */
public class PomodoroTimer {
    // Timer states
    public enum TimerState {
        READY, RUNNING, PAUSED, BREAK
    }
    
    // Constants for time intervals (in seconds)
    public static final int WORK_DURATION = 25 * 60; // 25 minutes
    public static final int SHORT_BREAK = 5 * 60;    // 5 minutes
    public static final int LONG_BREAK = 15 * 60;    // 15 minutes
    
    // Instance variables
    private int timeRemaining;
    private int totalTime;
    private TimerState state;
    private int completedPomodoros;
    private boolean isWorkSession;
    private int customWorkDuration; // Custom work duration in seconds (0 = use default)
    
    /**
     * Constructor - initializes timer to ready state
     */
    public PomodoroTimer() {
        this.state = TimerState.READY;
        this.completedPomodoros = 0;
        this.isWorkSession = true;
        this.customWorkDuration = 0;
        reset();
    }
    
    /**
     * Sets a custom work duration for current session
     * @param minutes Duration in minutes (0 = use default 25 min)
     */
    public void setCustomWorkDuration(int minutes) {
        this.customWorkDuration = minutes * 60; // Convert to seconds
        if (isWorkSession && state == TimerState.READY) {
            reset(); // Apply new duration
        }
    }
    
    /**
     * Gets current work duration
     * @return Duration in seconds
     */
    public int getCurrentWorkDuration() {
        return customWorkDuration > 0 ? customWorkDuration : WORK_DURATION;
    }
    
    /**
     * Clears custom duration (revert to default)
     */
    public void clearCustomDuration() {
        this.customWorkDuration = 0;
        if (isWorkSession && state == TimerState.READY) {
            reset();
        }
    }
    
    /**
     * Starts or resumes the timer
     */
    public void start() {
        if (state == TimerState.READY || state == TimerState.PAUSED) {
            state = TimerState.RUNNING;
        }
    }
    
    /**
     * Pauses the timer
     */
    public void pause() {
        if (state == TimerState.RUNNING) {
            state = TimerState.PAUSED;
        }
    }
    
    /**
     * Resets the timer to initial state
     */
    public void reset() {
        if (isWorkSession) {
            int workDuration = getCurrentWorkDuration();
            timeRemaining = workDuration;
            totalTime = workDuration;
        } else {
            timeRemaining = SHORT_BREAK;
            totalTime = SHORT_BREAK;
        }
        state = TimerState.READY;
    }
    
    /**
     * Decrements the timer by one second
     * @return true if timer reached zero, false otherwise
     */
    public boolean tick() {
        if (state == TimerState.RUNNING && timeRemaining > 0) {
            timeRemaining--;
            if (timeRemaining == 0) {
                handleTimerComplete();
                return true;
            }
        }
        return false;
    }
    
    /**
     * Handles timer completion and switches between work/break sessions
     */
    private void handleTimerComplete() {
        if (isWorkSession) {
            completedPomodoros++;
            isWorkSession = false;
            // Every 4 pomodoros, take a longer break
            if (completedPomodoros % 4 == 0) {
                timeRemaining = LONG_BREAK;
                totalTime = LONG_BREAK;
            } else {
                timeRemaining = SHORT_BREAK;
                totalTime = SHORT_BREAK;
            }
        } else {
            isWorkSession = true;
            int workDuration = getCurrentWorkDuration();
            timeRemaining = workDuration;
            totalTime = workDuration;
        }
        state = TimerState.READY;
    }
    
    /**
     * Skips current session and moves to next
     */
    public void skipSession() {
        handleTimerComplete();
    }
    
    // Getters
    public int getTimeRemaining() {
        return timeRemaining;
    }
    
    public int getTotalTime() {
        return totalTime;
    }
    
    public TimerState getState() {
        return state;
    }
    
    public int getCompletedPomodoros() {
        return completedPomodoros;
    }
    
    public boolean isWorkSession() {
        return isWorkSession;
    }
    
    /**
     * Returns time as formatted string MM:SS
     */
    public String getFormattedTime() {
        int minutes = timeRemaining / 60;
        int seconds = timeRemaining % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
    
    /**
     * Returns progress percentage (0.0 to 1.0)
     */
    public double getProgress() {
        return 1.0 - ((double) timeRemaining / totalTime);
    }
}
