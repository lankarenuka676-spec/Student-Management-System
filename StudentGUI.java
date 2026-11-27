
package com.student.management;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentGUI extends JFrame {

    private JTextField txtId, txtName, txtAge, txtCourse;
    private JTable table;
    private DefaultTableModel model;

    public StudentGUI() {

        setTitle("Student Management System");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // Heading
        JLabel heading = new JLabel(
            "STUDENT MANAGEMENT SYSTEM",
            JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 25));

        // Input Fields
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        txtId = new JTextField();
        txtName = new JTextField();
        txtAge = new JTextField();
        txtCourse = new JTextField();

        formPanel.add(new JLabel("Student ID:"));
        formPanel.add(txtId);

        formPanel.add(new JLabel("Student Name:"));
        formPanel.add(txtName);

        formPanel.add(new JLabel("Age:"));
        formPanel.add(txtAge);

        formPanel.add(new JLabel("Course:"));
        formPanel.add(txtCourse);

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 10, 10));

        JButton btnAdd = new JButton("Add Student");
        JButton btnView = new JButton("View All Students");
        JButton btnSearch = new JButton("Search Student");
        JButton btnUpdate = new JButton("Update Student");
        JButton btnDelete = new JButton("Delete Student");
        JButton btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnView);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        // Top Panel
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));

        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Student Table
        model = new DefaultTableModel(
            new String[]{"ID", "Name", "Age", "Course"}, 0
        );

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        // Button Actions
        btnAdd.addActionListener(e -> addStudent());

        btnView.addActionListener(e -> viewStudents());

        btnSearch.addActionListener(e -> searchStudent());

        btnUpdate.addActionListener(e -> updateStudent());

        btnDelete.addActionListener(e -> deleteStudent());

        // CLEAR BUTTON ACTION
        btnClear.addActionListener(e -> clearFields());

        // Load Students
        viewStudents();
    }

    // 1. Add Student
    private void addStudent() {

        try {

            int id = Integer.parseInt(txtId.getText().trim());

            String name = txtName.getText().trim();

            int age = Integer.parseInt(txtAge.getText().trim());

            String course = txtCourse.getText().trim();

            if (name.isEmpty() || course.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");

                return;
            }

            Student s = new Student(id, name, age, course);

            boolean result = StudentDAO.addStudent(s);

            if (result) {

                JOptionPane.showMessageDialog(this,
                    "Student Added Successfully!");

                viewStudents();

                clearFields();

            } else {

                JOptionPane.showMessageDialog(this,
                    "Unable to add student!");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "Enter valid ID and Age!");
        }
    }

    // 2. View All Students
    private void viewStudents() {

        model.setRowCount(0);

        ArrayList<Student> list = StudentDAO.getAllStudents();

        for (Student s : list) {

            model.addRow(new Object[]{
                s.id,
                s.name,
                s.age,
                s.course
            });
        }
    }

    // 3. Search Student
    private void searchStudent() {

        try {

            int id = Integer.parseInt(txtId.getText().trim());

            Student s = StudentDAO.searchStudent(id);

            if (s != null) {

                txtName.setText(s.name);

                txtAge.setText(String.valueOf(s.age));

                txtCourse.setText(s.course);

                JOptionPane.showMessageDialog(this,
                    "Student Found Successfully!");

            } else {

                JOptionPane.showMessageDialog(this,
                    "Student Not Found!");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "Enter a valid Student ID!");
        }
    }

    // 4. Update Student
    private void updateStudent() {

        try {

            int id = Integer.parseInt(txtId.getText().trim());

            String name = txtName.getText().trim();

            int age = Integer.parseInt(txtAge.getText().trim());

            String course = txtCourse.getText().trim();

            if (name.isEmpty() || course.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");

                return;
            }

            Student s = new Student(id, name, age, course);

            boolean result = StudentDAO.updateStudent(s);

            if (result) {

                JOptionPane.showMessageDialog(this,
                    "Student Updated Successfully!");

                viewStudents();

                clearFields();

            } else {

                JOptionPane.showMessageDialog(this,
                    "Student Not Found!");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "Enter valid ID and Age!");
        }
    }

    // 5. Delete Student
    private void deleteStudent() {

        try {

            int id = Integer.parseInt(txtId.getText().trim());

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {

                boolean result = StudentDAO.deleteStudent(id);

                if (result) {

                    JOptionPane.showMessageDialog(this,
                        "Student Deleted Successfully!");

                    viewStudents();

                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(this,
                        "Student Not Found!");
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "Enter a valid Student ID!");
        }
    }

    // 6. CLEAR BUTTON
    private void clearFields() {

        txtId.setText("");

        txtName.setText("");

        txtAge.setText("");

        txtCourse.setText("");

        table.clearSelection();

        txtId.requestFocusInWindow();

        JOptionPane.showMessageDialog(this,
            "All Fields Cleared Successfully!");
    }

    // Main Method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            StudentGUI gui = new StudentGUI();

            gui.setVisible(true);
        });
    }
}
