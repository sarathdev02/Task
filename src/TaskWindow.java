package com.taskapp.ui;

import com.taskapp.model.Task;

import javax.swing.*;
import java.awt.*;

public class TaskWindow extends JFrame {
    private final JTextField taskInputField;
    private final JComboBox<String> priorityBox;
    private final DefaultListModel<Task> listModel;
    private final JList<Task> taskList;

    public TaskWindow() {
        // Window Configuration
        setTitle("IntelliJ Task Manager");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        setLayout(new BorderLayout(10, 10));

        // Top Panel: Input Controls
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));

        taskInputField = new JTextField(15);
        String[] priorities = {"Low", "Medium", "High"};
        priorityBox = new JComboBox<>(priorities);
        JButton addButton = new JButton("Add Task");

        inputPanel.add(new JLabel("Task:"));
        inputPanel.add(taskInputField);
        inputPanel.add(priorityBox);
        inputPanel.add(addButton);

        // Center Panel: Task List Display
        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        taskList.setFont(new Font("SansSerif", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(taskList);

        // Bottom Panel: Action Buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton deleteButton = new JButton("Remove Selected");
        bottomPanel.add(deleteButton);

        // Assembly
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Event Listeners
        addButton.addActionListener(e -> addTask());
        deleteButton.addActionListener(e -> removeSelectedTask());
    }

    private void addTask() {
        String text = taskInputField.getText().trim();
        if (!text.isEmpty()) {
            String priority = (String) priorityBox.getSelectedItem();
            Task newTask = new Task(text, priority);
            listModel.addElement(newTask);
            taskInputField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Please enter a task description.",
                    "Input Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void removeSelectedTask() {
        int selectedIndex = taskList.getSelectedIndex();
        if (selectedIndex != -1) {
            listModel.remove(selectedIndex);
        } else {
            JOptionPane.showMessageDialog(this, "Select a task to remove.",
                    "Selection Error", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void display() {
        SwingUtilities.invokeLater(() -> setVisible(true));
    }
}

