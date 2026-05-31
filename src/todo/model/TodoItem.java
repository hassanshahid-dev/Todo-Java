package todo.model;

public class TodoItem {
    private String task;
    private boolean completed;

    public TodoItem(String task) {
        if (task == null || task.trim().isEmpty()) {
            throw new IllegalArgumentException("Task cannot be empty.");
        }
        this.task = task.trim();
        this.completed = false;
    }

    public String getTask() { return task; }
    public boolean isCompleted() { return completed; }
    public void markCompleted() { this.completed = true; }

    @Override
    public String toString() {
        return (completed ? "[Done] " : "[   ] ") + task;
    }
}