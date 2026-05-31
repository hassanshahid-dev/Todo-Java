package todo.ui;

import todo.model.TodoManager;
import javax.swing.*;
import java.awt.*;

public class TodoAppUI extends JFrame {

    private TodoManager manager = new TodoManager();
    private DefaultListModel<String> listModel = new DefaultListModel<>();
    private JList<String> taskList;
    private JTextField taskInput;
    private JLabel statusLabel;

    public TodoAppUI() {
        setTitle("To-Do List Manager");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(buildInputPanel(), BorderLayout.NORTH);
        add(buildListPanel(), BorderLayout.CENTER);
        add(buildButtonPanel(), BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel buildInputPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("New Task"));
        taskInput = new JTextField();
        JButton addBtn = new JButton("Add Task");
        addBtn.setBackground(new Color(0, 153, 76));
        addBtn.setForeground(Color.BLACK);
        addBtn.addActionListener(e -> handleAddTask()); // Event Handling
        panel.add(taskInput, BorderLayout.CENTER);
        panel.add(addBtn, BorderLayout.EAST);
        return panel;
    }

    private JScrollPane buildListPanel() {
        taskList = new JList<>(listModel);
        taskList.setFont(new Font("Arial", Font.PLAIN, 14));
        return new JScrollPane(taskList);
    }

    private JPanel buildButtonPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));

        JPanel buttons = new JPanel(new FlowLayout());
        JButton doneBtn   = new JButton("Mark Done");
        JButton deleteBtn = new JButton("Delete");

        doneBtn.setBackground(new Color(0, 102, 204));
        doneBtn.setForeground(Color.BLACK);
        deleteBtn.setBackground(new Color(204, 0, 0));
        deleteBtn.setForeground(Color.BLACK);

        doneBtn.addActionListener(e -> handleMarkDone());   // Event Handling
        deleteBtn.addActionListener(e -> handleDelete());   // Event Handling

        buttons.add(doneBtn);
        buttons.add(deleteBtn);

        statusLabel = new JLabel("Add a task to get started.");
        statusLabel.setForeground(new Color(0, 100, 0));

        panel.add(buttons, BorderLayout.CENTER);
        panel.add(statusLabel, BorderLayout.SOUTH);
        return panel;
    }

    // ── Handlers ──────────────────────────────────────────────────────────────

    private void handleAddTask() {
        try {
            String text = taskInput.getText();
            manager.addTask(text);               // throws if empty
            refreshList();
            taskInput.setText("");
            setStatus("Task added!", true);
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());          // Exception Handling
        }
    }

    private void handleMarkDone() {
        try {
            int index = taskList.getSelectedIndex();
            if (index == -1) throw new IllegalArgumentException("Please select a task first.");
            manager.markDone(index);
            refreshList();
            setStatus("Task marked as done.", true);
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());          // Exception Handling
        }
    }

    private void handleDelete() {
        try {
            int index = taskList.getSelectedIndex();
            if (index == -1) throw new IllegalArgumentException("Please select a task to delete.");
            manager.deleteTask(index);
            refreshList();
            setStatus("Task deleted.", true);
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());          // Exception Handling
        }
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private void refreshList() {
        listModel.clear();
        for (var item : manager.getAllTasks()) {
            listModel.addElement(item.toString());
        }
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
        setStatus(msg, false);
    }

    private void setStatus(String msg, boolean ok) {
        statusLabel.setText(msg);
        statusLabel.setForeground(ok ? new Color(0, 128, 0) : Color.RED);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TodoAppUI::new);
    }
}