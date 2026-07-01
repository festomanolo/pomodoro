import java.util.ArrayList;
import java.util.List;

/**
 * TaskManager.java
 * Manages the collection of tasks for the Pomodoro app
 */
public class TaskManager {
    private List<Task> tasks;
    private Task activeTask;
    
    /**
     * Constructor
     */
    public TaskManager() {
        this.tasks = new ArrayList<>();
        this.activeTask = null;
    }
    
    /**
     * Adds a new task
     * @param task The task to add
     */
    public void addTask(Task task) {
        tasks.add(task);
        if (activeTask == null) {
            activeTask = task;
        }
    }
    
    /**
     * Removes a task
     * @param index The index of the task to remove
     */
    public void removeTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            Task removed = tasks.remove(index);
            if (removed == activeTask) {
                activeTask = tasks.isEmpty() ? null : tasks.get(0);
            }
        }
    }
    
    /**
     * Sets the active task
     * @param index The index of the task to set as active
     */
    public void setActiveTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            activeTask = tasks.get(index);
        }
    }
    
    /**
     * Increments pomodoro count for active task
     */
    public void incrementActiveTaskPomodoros() {
        if (activeTask != null) {
            activeTask.incrementPomodoros();
        }
    }
    
    /**
     * Gets all tasks
     * @return List of all tasks
     */
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }
    
    /**
     * Gets the active task
     * @return The currently active task
     */
    public Task getActiveTask() {
        return activeTask;
    }
    
    /**
     * Gets total number of tasks
     * @return The task count
     */
    public int getTaskCount() {
        return tasks.size();
    }
    
    /**
     * Gets number of completed tasks
     * @return The completed task count
     */
    public int getCompletedTaskCount() {
        return (int) tasks.stream().filter(Task::isCompleted).count();
    }
    
    /**
     * Clears all completed tasks
     */
    public void clearCompletedTasks() {
        tasks.removeIf(Task::isCompleted);
        if (activeTask != null && activeTask.isCompleted()) {
            activeTask = tasks.isEmpty() ? null : tasks.get(0);
        }
    }
}
