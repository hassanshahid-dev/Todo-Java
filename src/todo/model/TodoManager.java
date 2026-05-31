package todo.model;

import java.util.ArrayList;
import java.util.List;

public class TodoManager {
    private List<TodoItem> items = new ArrayList<>();

    public void addTask(String task) {
        items.add(new TodoItem(task));
    }

    public void markDone(int index) {
        if (index < 0 || index >= items.size()) {
            throw new IllegalArgumentException("Invalid task selected.");
        }
        items.get(index).markCompleted();
    }

    public void deleteTask(int index) {
        if (index < 0 || index >= items.size()) {
            throw new IllegalArgumentException("Invalid task selected.");
        }
        items.remove(index);
    }

    public List<TodoItem> getAllTasks() {
        return items;
    }

    public int getTaskCount() {
        return items.size();
    }
}