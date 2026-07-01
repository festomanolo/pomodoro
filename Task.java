/**
 * Task.java
 * Represents a single task/to-do item in the Pomodoro app
 */
public class Task {
    private String description;
    private int estimatedPomodoros;
    private int completedPomodoros;
    private boolean completed;
    private long createdTime;
    private int customTimerMinutes; // Custom timer duration in minutes (0 = use default)
    
    /**
     * Constructor with default timer
     * @param description The task description
     * @param estimatedPomodoros Estimated number of pomodoros to complete
     */
    public Task(String description, int estimatedPomodoros) {
        this(description, estimatedPomodoros, 0); // 0 means use default
    }
    
    /**
     * Constructor with custom timer
     * @param description The task description
     * @param estimatedPomodoros Estimated number of pomodoros to complete
     * @param customTimerMinutes Custom timer duration (0 = use default 25 min)
     */
    public Task(String description, int estimatedPomodoros, int customTimerMinutes) {
        this.description = description;
        this.estimatedPomodoros = estimatedPomodoros;
        this.completedPomodoros = 0;
        this.completed = false;
        this.createdTime = System.currentTimeMillis();
        this.customTimerMinutes = customTimerMinutes;
    }
    
    /**
     * Increments the completed pomodoro count for this task
     */
    public void incrementPomodoros() {
        if (!completed) {
            completedPomodoros++;
            if (completedPomodoros >= estimatedPomodoros) {
                completed = true;
            }
        }
    }
    
    /**
     * Marks task as complete/incomplete
     */
    public void toggleComplete() {
        completed = !completed;
    }
    
    // Getters
    public String getDescription() {
        return description;
    }
    
    public int getEstimatedPomodoros() {
        return estimatedPomodoros;
    }
    
    public int getCompletedPomodoros() {
        return completedPomodoros;
    }
    
    public boolean isCompleted() {
        return completed;
    }
    
    public long getCreatedTime() {
        return createdTime;
    }
    
    public int getCustomTimerMinutes() {
        return customTimerMinutes;
    }
    
    public boolean hasCustomTimer() {
        return customTimerMinutes > 0;
    }
    
    // Setters
    public void setDescription(String description) {
        this.description = description;
    }
    
    public void setEstimatedPomodoros(int estimatedPomodoros) {
        this.estimatedPomodoros = estimatedPomodoros;
    }
    
    public void setCustomTimerMinutes(int customTimerMinutes) {
        this.customTimerMinutes = customTimerMinutes;
    }
    
    /**
     * Returns progress percentage (0-100)
     */
    public int getProgressPercentage() {
        if (estimatedPomodoros == 0) return 0;
        return Math.min(100, (completedPomodoros * 100) / estimatedPomodoros);
    }
    
    @Override
    public String toString() {
        if (hasCustomTimer()) {
            return String.format("%s [%d/%d 🍅] ⏱️%dmin", 
                description, completedPomodoros, estimatedPomodoros, customTimerMinutes);
        } else {
            return String.format("%s [%d/%d 🍅]", 
                description, completedPomodoros, estimatedPomodoros);
        }
    }
}
