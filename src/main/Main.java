package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        JFrame frame = new JFrame("Student Record Manager");
        frame.setSize(420, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        // ID Field with placeholder
        JTextField idField = new JTextField("Enter ID (numbers only)", 12);
        idField.setForeground(Color.GRAY);

        idField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (idField.getText().equals("Enter ID (numbers only)")) {
                    idField.setText("");
                    idField.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (idField.getText().isEmpty()) {
                    idField.setText("Enter ID (numbers only)");
                    idField.setForeground(Color.GRAY);
                }
            }
        });

        // Name Field with placeholder
        JTextField nameField = new JTextField("Enter name", 12);
        nameField.setForeground(Color.GRAY);

        nameField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (nameField.getText().equals("Enter name")) {
                    nameField.setText("");
                    nameField.setForeground(Color.BLACK);
                }
            }

            public void focusLost(FocusEvent e) {
                if (nameField.getText().isEmpty()) {
                    nameField.setText("Enter name");
                    nameField.setForeground(Color.GRAY);
                }
            }
        });

        JButton addBtn = new JButton("Add");
        JButton viewBtn = new JButton("View");
        JButton deleteBtn = new JButton("Delete");

        JTextArea output = new JTextArea(10, 30);
        output.setEditable(false);

        frame.add(new JLabel("ID:"));
        frame.add(idField);
        frame.add(new JLabel("Name:"));
        frame.add(nameField);

        frame.add(addBtn);
        frame.add(viewBtn);
        frame.add(deleteBtn);
        frame.add(new JScrollPane(output));

        // Add Student
        addBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();

                if (name.trim().isEmpty() || name.equals("Enter name")) {
                    output.setText("Please enter valid name\n");
                    return;
                }

                manager.addStudent(new Student(id, name));
                output.setText("Student added successfully\n");

            } catch (Exception ex) {
                output.setText("Invalid ID! Enter numbers only\n");
            }
        });

        // View Students
        viewBtn.addActionListener(e -> {
            StringBuilder data = new StringBuilder();
            for (Student s : manager.getStudents()) {
                data.append(s).append("\n");
            }

            if (data.length() == 0) {
                output.setText("No students found\n");
            } else {
                output.setText(data.toString());
            }
        });

        // Delete Student
        deleteBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                manager.deleteStudent(id);
                output.setText("Deleted (if existed)\n");
            } catch (Exception ex) {
                output.setText("Enter valid ID to delete\n");
            }
        });

        frame.setVisible(true);
    }
}