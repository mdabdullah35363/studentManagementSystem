import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class StudentManagementSystem extends JFrame implements ActionListener {
    private ArrayList<Student> students = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField idField, nameField, ageField, gpaField, searchField;
    private JButton addBtn, updateBtn, deleteBtn, searchBtn, clearBtn, exitBtn;

    public StudentManagementSystem() {
        setTitle("Student Management System - Java OOP + GUI");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Sample students (Bangladesh friendly)
        students.add(new Student("S001", "Ahmed Khan", 20, 3.8));
        students.add(new Student("S002", "Fatima Rahman", 19, 3.5));
        students.add(new Student("S003", "Rahim Hossain", 21, 3.9));

        // Table
        String[] columns = {"Student ID", "Name", "Age", "GPA"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Student Details"));

        inputPanel.add(new JLabel("Student ID:"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        inputPanel.add(ageField);

        inputPanel.add(new JLabel("GPA:"));
        gpaField = new JTextField();
        inputPanel.add(gpaField);

        // Buttons Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        addBtn = new JButton("Add Student");
        updateBtn = new JButton("Update");
        deleteBtn = new JButton("Delete");
        searchBtn = new JButton("Search");
        clearBtn = new JButton("Clear");
        exitBtn = new JButton("Exit");

        addBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        searchBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        exitBtn.addActionListener(this);

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(exitBtn);

        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search (ID or Name): "));
        searchField = new JTextField(20);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);

        // Main Layout
        setLayout(new BorderLayout(10, 10));
        add(searchPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(inputPanel, BorderLayout.NORTH);
        southPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);

        refreshTable();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Student s : students) {
            tableModel.addRow(new Object[]{
                    s.getId(),
                    s.getName(),
                    s.getAge(),
                    String.format("%.2f", s.getGpa())
            });
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        gpaField.setText("");
        searchField.setText("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBtn) addStudent();
        else if (e.getSource() == updateBtn) updateStudent();
        else if (e.getSource() == deleteBtn) deleteStudent();
        else if (e.getSource() == searchBtn) searchStudent();
        else if (e.getSource() == clearBtn) {
            clearFields();
            refreshTable();
        }
        else if (e.getSource() == exitBtn) System.exit(0);
    }

    private void addStudent() {
        try {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Student ID is required!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            // Check duplicate ID
            for (Student s : students) {
                if (s.getId().equalsIgnoreCase(id)) {
                    JOptionPane.showMessageDialog(this, "Student ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name is required!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int age = Integer.parseInt(ageField.getText().trim());
            double gpa = Double.parseDouble(gpaField.getText().trim());

            students.add(new Student(id, name, age, gpa));
            refreshTable();
            JOptionPane.showMessageDialog(this, "Student Added Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be integer and GPA must be a number!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student from the table to update", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String id = (String) tableModel.getValueAt(row, 0);
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                try {
                    String name = nameField.getText().trim();
                    if (!name.isEmpty()) s.setName(name);

                    String ageText = ageField.getText().trim();
                    if (!ageText.isEmpty()) s.setAge(Integer.parseInt(ageText));

                    String gpaText = gpaField.getText().trim();
                    if (!gpaText.isEmpty()) s.setGpa(Double.parseDouble(gpaText));

                    refreshTable();
                    JOptionPane.showMessageDialog(this, "Student Updated Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    clearFields();
                    return;
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid Age or GPA format!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    private void deleteStudent() {
        String id = idField.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Student ID to delete", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean found = false;
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                found = true;
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(this, "Student ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Delete student " + id + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            students.removeIf(s -> s.getId().equalsIgnoreCase(id));
            refreshTable();
            JOptionPane.showMessageDialog(this, "Student Deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        }
    }

    private void searchStudent() {
        String keyword = searchField.getText().trim().toLowerCase();
        if (keyword.isEmpty()) {
            refreshTable();
            return;
        }

        tableModel.setRowCount(0);
        for (Student s : students) {
            if (s.getId().toLowerCase().contains(keyword) || s.getName().toLowerCase().contains(keyword)) {
                tableModel.addRow(new Object[]{
                        s.getId(),
                        s.getName(),
                        s.getAge(),
                        String.format("%.2f", s.getGpa())
                });
            }
        }
    }


}
