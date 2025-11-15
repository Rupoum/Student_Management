package com.studentmanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

/**
 * StudentManagementGUI Class
 * Main GUI application for managing students
 */
public class StudentManagementGUI extends JFrame {
    private StudentDatabase database;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    
    // Input fields
    private JTextField nameField, emailField, courseField, gpaField, searchField;
    private JButton addButton, updateButton, deleteButton, clearButton, searchButton, refreshButton;
    private JLabel statsLabel;

    public StudentManagementGUI() {
        database = new StudentDatabase();
        initializeUI();
        loadTableData();
        updateStatistics();
    }

    private void initializeUI() {
        setTitle("Student Management System ");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel with BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Top panel - Title
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(0, 102, 204));
        JLabel titleLabel = new JLabel("🎓 Student Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);

        // Left panel - Input form
        JPanel inputPanel = createInputPanel();

        // Center panel - Table
        JPanel tablePanel = createTablePanel();

        // Bottom panel - Statistics
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statsLabel = new JLabel();
        statsLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        bottomPanel.add(statsLabel);

        // Add panels to main panel
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(inputPanel, BorderLayout.WEST);
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Student Information"));
        panel.setPreferredSize(new Dimension(300, 0));

        // Name
        panel.add(new JLabel("Name:"));
        nameField = new JTextField(20);
        panel.add(nameField);
        panel.add(Box.createVerticalStrut(10));

        // Email
        panel.add(new JLabel("Email:"));
        emailField = new JTextField(20);
        panel.add(emailField);
        panel.add(Box.createVerticalStrut(10));

        // Course
        panel.add(new JLabel("Course:"));
        courseField = new JTextField(20);
        panel.add(courseField);
        panel.add(Box.createVerticalStrut(10));

        // GPA
        panel.add(new JLabel("GPA (0.0-10.0):"));
        gpaField = new JTextField(20);
        panel.add(gpaField);
        panel.add(Box.createVerticalStrut(20));

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        
        addButton = new JButton("Add");
        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.WHITE);
        addButton.addActionListener(e -> addStudent());

        updateButton = new JButton("Update");
        updateButton.setBackground(new Color(52, 152, 219));
        updateButton.setForeground(Color.WHITE);
        updateButton.addActionListener(e -> updateStudent());

        deleteButton = new JButton("Delete");
        deleteButton.setBackground(new Color(231, 76, 60));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.addActionListener(e -> deleteStudent());

        clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> clearFields());

        searchButton = new JButton("Search");
        searchButton.setBackground(new Color(241, 196, 15));
        searchButton.addActionListener(e -> searchStudent());

        refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> {
            loadTableData();
            updateStatistics();
        });

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(refreshButton);

        panel.add(buttonPanel);
        panel.add(Box.createVerticalStrut(20));

        // Search panel
        panel.add(new JLabel("Quick Search:"));
        searchField = new JTextField(20);
        searchField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                searchStudent();
            }
        });
        panel.add(searchField);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Student Records"));

        // Table columns
        String[] columns = {"ID", "Name", "Email", "Course", "GPA"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };

        studentTable = new JTable(tableModel);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        studentTable.setRowHeight(25);
        studentTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        // Add selection listener
        studentTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = studentTable.getSelectedRow();
                if (row >= 0) {
                    nameField.setText(tableModel.getValueAt(row, 1).toString());
                    emailField.setText(tableModel.getValueAt(row, 2).toString());
                    courseField.setText(tableModel.getValueAt(row, 3).toString());
                    gpaField.setText(tableModel.getValueAt(row, 4).toString());
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(studentTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void loadTableData() {
        tableModel.setRowCount(0); // Clear table
        for (Student student : database.getAllStudents()) {
            Object[] row = {
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getCourse(),
                String.format("%.2f", student.getGpa())
            };
            tableModel.addRow(row);
        }
    }

    private void addStudent() {
        try {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String course = courseField.getText().trim();
            double gpa = Double.parseDouble(gpaField.getText().trim());

            if (name.isEmpty() || email.isEmpty() || course.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (gpa < 0 || gpa > 10) {
                JOptionPane.showMessageDialog(this, "GPA must be between 0 and 10!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            database.addStudent(name, email, course, gpa);
            loadTableData();
            updateStatistics();
            clearFields();
            JOptionPane.showMessageDialog(this, "Student added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid GPA format!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a student to update!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String course = courseField.getText().trim();
            double gpa = Double.parseDouble(gpaField.getText().trim());

            if (database.updateStudent(id, name, email, course, gpa)) {
                loadTableData();
                updateStatistics();
                clearFields();
                JOptionPane.showMessageDialog(this, "Student updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid GPA format!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a student to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this student?", 
                                                     "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            if (database.deleteStudent(id)) {
                loadTableData();
                updateStatistics();
                clearFields();
                JOptionPane.showMessageDialog(this, "Student deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private void searchStudent() {
        String searchTerm = searchField.getText().trim();
        if (searchTerm.isEmpty()) {
            loadTableData();
            return;
        }

        tableModel.setRowCount(0);
        for (Student student : database.searchByName(searchTerm)) {
            Object[] row = {
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getCourse(),
                String.format("%.2f", student.getGpa())
            };
            tableModel.addRow(row);
        }
    }

    private void clearFields() {
        nameField.setText("");
        emailField.setText("");
        courseField.setText("");
        gpaField.setText("");
        searchField.setText("");
        studentTable.clearSelection();
    }

    private void updateStatistics() {
        int total = database.getTotalStudents();
        double avgGPA = database.getAverageGPA();
        statsLabel.setText(String.format("📊 Total Students: %d | Average GPA: %.2f", total, avgGPA));
    }

    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            StudentManagementGUI gui = new StudentManagementGUI();
            gui.setVisible(true);
        });
    }
}
