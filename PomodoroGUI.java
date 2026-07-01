import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * PomodoroGUI.java
 * Enhanced GUI with task management, statistics, and modern features
 */
public class PomodoroGUI extends JFrame {
    // Color scheme - Dark mode with accent colors
    private static final Color BACKGROUND_COLOR = new Color(28, 28, 30);
    private static final Color SURFACE_COLOR = new Color(44, 44, 46);
    private static final Color CARD_COLOR = new Color(58, 58, 60);
    private static final Color TEXT_COLOR = new Color(255, 255, 255);
    private static final Color SECONDARY_TEXT = new Color(174, 174, 178);
    private static final Color ACCENT_COLOR = new Color(10, 132, 255);
    private static final Color SUCCESS_COLOR = new Color(48, 209, 88);
    private static final Color WARNING_COLOR = new Color(255, 69, 58);
    private static final Color PURPLE_ACCENT = new Color(191, 90, 242);
    
    // Components
    private PomodoroTimer timer;
    private TaskManager taskManager;
    private JLabel timeLabel;
    private JLabel statusLabel;
    private JLabel pomodoroCountLabel;
    private JLabel activeTaskLabel;
    private JButton startPauseButton;
    private JButton resetButton;
    private JButton skipButton;
    private JProgressBar progressBar;
    private Timer swingTimer;
    private DefaultListModel<String> taskListModel;
    private JList<String> taskList;
    private JLabel statsLabel;
    private JButton addTaskButton;
    
    /**
     * Constructor
     */
    public PomodoroGUI() {
        timer = new PomodoroTimer();
        taskManager = new TaskManager();
        initializeUI();
        setupTimer();
    }
    
    /**
     * Initializes all UI components
     */
    private void initializeUI() {
        setTitle("Focus Timer Pro");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(BACKGROUND_COLOR);
        setLayout(new BorderLayout(20, 0));
        
        // Left panel - Timer
        JPanel leftPanel = createTimerPanel();
        leftPanel.setPreferredSize(new Dimension(500, 650));
        
        // Right panel - Tasks
        JPanel rightPanel = createTaskPanel();
        rightPanel.setPreferredSize(new Dimension(380, 650));
        
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);
    }
    
    /**
     * Creates the timer panel
     */
    private JPanel createTimerPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 20));
        
        panel.add(createHeaderPanel());
        panel.add(Box.createVerticalStrut(20));
        panel.add(createActiveTaskPanel());
        panel.add(Box.createVerticalStrut(20));
        panel.add(createTimerDisplayPanel());
        panel.add(Box.createVerticalStrut(20));
        panel.add(createProgressPanel());
        panel.add(Box.createVerticalStrut(30));
        panel.add(createButtonPanel());
        panel.add(Box.createVerticalStrut(30));
        panel.add(createStatsPanel());
        
        return panel;
    }
    
    /**
     * Creates header panel
     */
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND_COLOR);
        panel.setLayout(new FlowLayout(FlowLayout.LEFT));
        
        JLabel titleLabel = new JLabel("⏱️ FOCUS TIMER PRO");
        titleLabel.setFont(new Font("SF Pro Display", Font.BOLD, 18));
        titleLabel.setForeground(TEXT_COLOR);
        
        panel.add(titleLabel);
        return panel;
    }
    
    /**
     * Creates active task display panel
     */
    private JPanel createActiveTaskPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(SURFACE_COLOR);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel label = new JLabel("CURRENT TASK");
        label.setFont(new Font("SF Pro Display", Font.PLAIN, 11));
        label.setForeground(SECONDARY_TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        activeTaskLabel = new JLabel("No task selected");
        activeTaskLabel.setFont(new Font("SF Pro Display", Font.BOLD, 16));
        activeTaskLabel.setForeground(TEXT_COLOR);
        activeTaskLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(activeTaskLabel);
        
        return panel;
    }
    
    /**
     * Creates timer display panel
     */
    private JPanel createTimerDisplayPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(SURFACE_COLOR);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        
        statusLabel = new JLabel("WORK SESSION");
        statusLabel.setFont(new Font("SF Pro Display", Font.PLAIN, 14));
        statusLabel.setForeground(SUCCESS_COLOR);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        timeLabel = new JLabel(timer.getFormattedTime());
        timeLabel.setFont(new Font("SF Pro Display", Font.BOLD, 72));
        timeLabel.setForeground(TEXT_COLOR);
        timeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        pomodoroCountLabel = new JLabel("🍅 Today: 0 Pomodoros");
        pomodoroCountLabel.setFont(new Font("SF Pro Display", Font.PLAIN, 13));
        pomodoroCountLabel.setForeground(SECONDARY_TEXT);
        pomodoroCountLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(statusLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(timeLabel);
        panel.add(Box.createVerticalStrut(15));
        panel.add(pomodoroCountLabel);
        
        return panel;
    }
    
    /**
     * Creates progress bar panel
     */
    private JPanel createProgressPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND_COLOR);
        panel.setLayout(new BorderLayout());
        panel.setMaximumSize(new Dimension(500, 8));
        
        progressBar = new JProgressBar(0, 100);
        progressBar.setValue(0);
        progressBar.setStringPainted(false);
        progressBar.setForeground(ACCENT_COLOR);
        progressBar.setBackground(SURFACE_COLOR);
        progressBar.setBorderPainted(false);
        progressBar.setPreferredSize(new Dimension(400, 8));
        
        panel.add(progressBar, BorderLayout.CENTER);
        return panel;
    }
    
    /**
     * Creates button control panel
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND_COLOR);
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 12, 0));
        
        startPauseButton = createStyledButton("START", ACCENT_COLOR);
        startPauseButton.setPreferredSize(new Dimension(160, 50));
        startPauseButton.addActionListener(e -> handleStartPause());
        
        resetButton = createStyledButton("RESET", SURFACE_COLOR);
        resetButton.setPreferredSize(new Dimension(100, 50));
        resetButton.addActionListener(e -> handleReset());
        
        skipButton = createStyledButton("SKIP", SURFACE_COLOR);
        skipButton.setPreferredSize(new Dimension(100, 50));
        skipButton.addActionListener(e -> handleSkip());
        
        panel.add(startPauseButton);
        panel.add(resetButton);
        panel.add(skipButton);
        
        return panel;
    }
    
    /**
     * Creates statistics panel
     */
    private JPanel createStatsPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(CARD_COLOR);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel titleLabel = new JLabel("📊 DAILY STATS");
        titleLabel.setFont(new Font("SF Pro Display", Font.BOLD, 12));
        titleLabel.setForeground(SECONDARY_TEXT);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        statsLabel = new JLabel(getStatsText());
        statsLabel.setFont(new Font("SF Pro Display", Font.PLAIN, 13));
        statsLabel.setForeground(TEXT_COLOR);
        statsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(statsLabel);
        
        return panel;
    }
    
    /**
     * Creates task management panel
     */
    private JPanel createTaskPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(0, 15));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 20, 40, 40));
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(BACKGROUND_COLOR);
        
        JLabel taskTitle = new JLabel("📝 TASKS");
        taskTitle.setFont(new Font("SF Pro Display", Font.BOLD, 16));
        taskTitle.setForeground(TEXT_COLOR);
        
        addTaskButton = createStyledButton("+ ADD", PURPLE_ACCENT);
        addTaskButton.setPreferredSize(new Dimension(80, 35));
        addTaskButton.addActionListener(e -> showAddTaskDialog());
        
        headerPanel.add(taskTitle, BorderLayout.WEST);
        headerPanel.add(addTaskButton, BorderLayout.EAST);
        
        // Task list
        taskListModel = new DefaultListModel<>();
        taskList = new JList<>(taskListModel);
        taskList.setBackground(SURFACE_COLOR);
        taskList.setForeground(TEXT_COLOR);
        taskList.setFont(new Font("SF Pro Display", Font.PLAIN, 13));
        taskList.setSelectionBackground(ACCENT_COLOR);
        taskList.setSelectionForeground(TEXT_COLOR);
        taskList.setCellRenderer(new TaskCellRenderer());
        taskList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = taskList.locationToIndex(e.getPoint());
                    if (index >= 0) {
                        taskManager.setActiveTask(index);
                        applyActiveTaskTimer();
                        updateUI();
                    }
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBackground(SURFACE_COLOR);
        scrollPane.setBorder(BorderFactory.createLineBorder(CARD_COLOR, 1));
        
        // Action buttons
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        actionPanel.setBackground(BACKGROUND_COLOR);
        
        JButton deleteButton = createStyledButton("DELETE", WARNING_COLOR);
        deleteButton.setPreferredSize(new Dimension(100, 35));
        deleteButton.addActionListener(e -> deleteSelectedTask());
        
        JButton clearButton = createStyledButton("CLEAR DONE", SURFACE_COLOR);
        clearButton.setPreferredSize(new Dimension(120, 35));
        clearButton.addActionListener(e -> clearCompletedTasks());
        
        actionPanel.add(deleteButton);
        actionPanel.add(clearButton);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(actionPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    /**
     * Custom cell renderer for task list
     */
    private class TaskCellRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value,
                int index, boolean isSelected, boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(
                list, value, index, isSelected, cellHasFocus);
            
            label.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
            
            if (!isSelected) {
                label.setBackground(SURFACE_COLOR);
                label.setForeground(TEXT_COLOR);
            }
            
            Task task = taskManager.getAllTasks().get(index);
            if (task.isCompleted()) {
                label.setForeground(SECONDARY_TEXT);
            }
            if (task == taskManager.getActiveTask()) {
                label.setForeground(SUCCESS_COLOR);
            }
            
            return label;
        }
    }
    
    /**
     * Shows dialog to add a new task
     */
    private void showAddTaskDialog() {
        JDialog dialog = new JDialog(this, "Add New Task", true);
        dialog.setLayout(new BorderLayout(15, 15));
        dialog.setSize(400, 320);
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(BACKGROUND_COLOR);
        
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel descLabel = new JLabel("Task Description:");
        descLabel.setForeground(TEXT_COLOR);
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextField descField = new JTextField();
        descField.setPreferredSize(new Dimension(340, 35));
        descField.setMaximumSize(new Dimension(340, 35));
        descField.setFont(new Font("SF Pro Display", Font.PLAIN, 14));
        descField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel pomLabel = new JLabel("Estimated Pomodoros:");
        pomLabel.setForeground(TEXT_COLOR);
        pomLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JSpinner pomSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 20, 1));
        pomSpinner.setPreferredSize(new Dimension(100, 35));
        pomSpinner.setMaximumSize(new Dimension(100, 35));
        pomSpinner.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Custom timer checkbox and spinner
        JCheckBox customTimerCheck = new JCheckBox("Use custom timer duration");
        customTimerCheck.setForeground(TEXT_COLOR);
        customTimerCheck.setBackground(BACKGROUND_COLOR);
        customTimerCheck.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel timerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        timerPanel.setBackground(BACKGROUND_COLOR);
        timerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        timerPanel.setMaximumSize(new Dimension(340, 35));
        
        JSpinner timerSpinner = new JSpinner(new SpinnerNumberModel(25, 1, 120, 5));
        timerSpinner.setPreferredSize(new Dimension(80, 30));
        timerSpinner.setEnabled(false);
        
        JLabel minutesLabel = new JLabel("minutes per session");
        minutesLabel.setForeground(SECONDARY_TEXT);
        minutesLabel.setFont(new Font("SF Pro Display", Font.PLAIN, 12));
        
        timerPanel.add(timerSpinner);
        timerPanel.add(minutesLabel);
        
        customTimerCheck.addActionListener(e -> {
            timerSpinner.setEnabled(customTimerCheck.isSelected());
        });
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton addBtn = createStyledButton("ADD TASK", ACCENT_COLOR);
        addBtn.setPreferredSize(new Dimension(120, 40));
        addBtn.addActionListener(e -> {
            String desc = descField.getText().trim();
            if (!desc.isEmpty()) {
                int pomodoros = (Integer) pomSpinner.getValue();
                int customTimer = customTimerCheck.isSelected() ? (Integer) timerSpinner.getValue() : 0;
                Task task = new Task(desc, pomodoros, customTimer);
                taskManager.addTask(task);
                updateTaskList();
                updateUI();
                dialog.dispose();
            }
        });
        
        JButton cancelBtn = createStyledButton("CANCEL", SURFACE_COLOR);
        cancelBtn.setPreferredSize(new Dimension(100, 40));
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(cancelBtn);
        buttonPanel.add(addBtn);
        
        contentPanel.add(descLabel);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(descField);
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(pomLabel);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(pomSpinner);
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(customTimerCheck);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(timerPanel);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(buttonPanel);
        
        dialog.add(contentPanel, BorderLayout.CENTER);
        dialog.setVisible(true);
    }
    
    /**
     * Applies the active task's custom timer duration (if any)
     */
    private void applyActiveTaskTimer() {
        Task activeTask = taskManager.getActiveTask();
        if (activeTask != null && activeTask.hasCustomTimer()) {
            timer.setCustomWorkDuration(activeTask.getCustomTimerMinutes());
        } else {
            timer.clearCustomDuration();
        }
        // Reset timer to apply new duration
        if (timer.getState() != PomodoroTimer.TimerState.RUNNING) {
            timer.reset();
        }
    }
    
    /**
     * Deletes the selected task
     */
    private void deleteSelectedTask() {
        int index = taskList.getSelectedIndex();
        if (index >= 0) {
            taskManager.removeTask(index);
            updateTaskList();
            updateUI();
        }
    }
    
    /**
     * Clears all completed tasks
     */
    private void clearCompletedTasks() {
        taskManager.clearCompletedTasks();
        updateTaskList();
        updateUI();
    }
    
    /**
     * Updates the task list display
     */
    private void updateTaskList() {
        taskListModel.clear();
        List<Task> tasks = taskManager.getAllTasks();
        for (Task task : tasks) {
            String prefix = task.isCompleted() ? "✓ " : "○ ";
            taskListModel.addElement(prefix + task.toString());
        }
    }
    
    /**
     * Creates a styled button
     */
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("SF Pro Display", Font.BOLD, 13));
        button.setForeground(TEXT_COLOR);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(brighten(bgColor, 1.15f));
            }
            public void mouseExited(MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    /**
     * Sets up the Swing timer
     */
    private void setupTimer() {
        swingTimer = new Timer(1000, e -> {
            if (timer.tick()) {
                // Timer completed
                if (timer.isWorkSession()) {
                    // Just finished a break, starting work
                } else {
                    // Just finished work, increment task pomodoros
                    taskManager.incrementActiveTaskPomodoros();
                    updateTaskList();
                }
                playNotificationSound();
                showNotification();
            }
            updateUI();
        });
    }
    
    /**
     * Handles start/pause button
     */
    private void handleStartPause() {
        if (timer.getState() == PomodoroTimer.TimerState.RUNNING) {
            timer.pause();
            swingTimer.stop();
            startPauseButton.setText("RESUME");
        } else {
            // Apply active task's custom timer before starting
            if (timer.getState() == PomodoroTimer.TimerState.READY && timer.isWorkSession()) {
                applyActiveTaskTimer();
            }
            timer.start();
            swingTimer.start();
            startPauseButton.setText("PAUSE");
        }
        updateUI();
    }
    
    /**
     * Handles reset button
     */
    private void handleReset() {
        timer.reset();
        swingTimer.stop();
        startPauseButton.setText("START");
        updateUI();
    }
    
    /**
     * Handles skip button
     */
    private void handleSkip() {
        timer.skipSession();
        swingTimer.stop();
        startPauseButton.setText("START");
        updateUI();
    }
    
    /**
     * Updates all UI elements
     */
    private void updateUI() {
        timeLabel.setText(timer.getFormattedTime());
        
        if (timer.isWorkSession()) {
            statusLabel.setText("WORK SESSION");
            statusLabel.setForeground(SUCCESS_COLOR);
            
            // Show custom timer indicator
            Task activeTask = taskManager.getActiveTask();
            if (activeTask != null && activeTask.hasCustomTimer()) {
                statusLabel.setText("WORK SESSION ⏱️" + activeTask.getCustomTimerMinutes() + "min");
            }
        } else {
            statusLabel.setText("BREAK TIME");
            statusLabel.setForeground(WARNING_COLOR);
        }
        
        int progress = (int) (timer.getProgress() * 100);
        progressBar.setValue(progress);
        
        pomodoroCountLabel.setText("🍅 Today: " + timer.getCompletedPomodoros() + " Pomodoros");
        
        Task activeTask = taskManager.getActiveTask();
        if (activeTask != null) {
            activeTaskLabel.setText(activeTask.getDescription());
        } else {
            activeTaskLabel.setText("No task selected");
        }
        
        statsLabel.setText(getStatsText());
        
        boolean isRunning = timer.getState() == PomodoroTimer.TimerState.RUNNING;
        resetButton.setEnabled(!isRunning);
        skipButton.setEnabled(!isRunning);
    }
    
    /**
     * Gets statistics text
     */
    private String getStatsText() {
        int total = taskManager.getTaskCount();
        int completed = taskManager.getCompletedTaskCount();
        int focusMinutes = timer.getCompletedPomodoros() * 25;
        
        return String.format(
            "<html>Tasks: %d/%d completed<br>Focus time: %d minutes</html>",
            completed, total, focusMinutes
        );
    }
    
    /**
     * Shows a notification when timer completes
     */
    private void showNotification() {
        String message = timer.isWorkSession() ? 
            "Break time is over! Ready to focus?" : 
            "Great work! Time for a break!";
        
        JOptionPane.showMessageDialog(this, message, "Timer Complete", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Plays notification sound
     */
    private void playNotificationSound() {
        Toolkit.getDefaultToolkit().beep();
    }
    
    /**
     * Brightens a color
     */
    private Color brighten(Color color, float factor) {
        int r = Math.min(255, (int) (color.getRed() * factor));
        int g = Math.min(255, (int) (color.getGreen() * factor));
        int b = Math.min(255, (int) (color.getBlue() * factor));
        return new Color(r, g, b);
    }
    
    /**
     * Main method
     */
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            PomodoroGUI gui = new PomodoroGUI();
            gui.setVisible(true);
        });
    }
}
