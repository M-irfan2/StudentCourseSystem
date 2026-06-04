package com.student;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentForm extends JFrame {

    private JTextField txtName, txtRoll, txtEmail, txtGPA;
    private JTable table;
    private DefaultTableModel model;

    public StudentForm() {
        setTitle("Student Management");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 700, 500);
        setLocationRelativeTo(null);

        JPanel contentPane = new JPanel();
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(20, 20, 80, 25);
        contentPane.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(100, 20, 150, 25);
        contentPane.add(txtName);

        JLabel lblRoll = new JLabel("Roll No:");
        lblRoll.setBounds(270, 20, 80, 25);
        contentPane.add(lblRoll);

        txtRoll = new JTextField();
        txtRoll.setBounds(350, 20, 150, 25);
        contentPane.add(txtRoll);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(20, 60, 80, 25);
        contentPane.add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(100, 60, 150, 25);
        contentPane.add(txtEmail);

        JLabel lblGPA = new JLabel("GPA:");
        lblGPA.setBounds(270, 60, 80, 25);
        contentPane.add(lblGPA);

        txtGPA = new JTextField();
        txtGPA.setBounds(350, 60, 150, 25);
        contentPane.add(txtGPA);

        JButton btnAdd = new JButton("Add");
        btnAdd.setBounds(20, 100, 80, 30);
        btnAdd.setBackground(new Color(39, 174, 96));
        btnAdd.setForeground(Color.WHITE);
        contentPane.add(btnAdd);

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(110, 100, 80, 30);
        btnUpdate.setBackground(new Color(41, 128, 185));
        btnUpdate.setForeground(Color.WHITE);
        contentPane.add(btnUpdate);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(200, 100, 80, 30);
        btnDelete.setBackground(new Color(192, 57, 43));
        btnDelete.setForeground(Color.WHITE);
        contentPane.add(btnDelete);

        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(290, 100, 80, 30);
        contentPane.add(btnClear);
        JButton btnBack = new JButton("Back");
        btnBack.setBounds(390, 100, 80, 30);
        btnBack.setBackground(new Color(52, 73, 94));
        btnBack.setForeground(Color.WHITE);
        contentPane.add(btnBack);

        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Roll No");
        model.addColumn("Email");
        model.addColumn("GPA");

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 150, 650, 300);
        contentPane.add(scrollPane);

        loadStudents();

        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addStudent();
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateStudent();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteStudent();
            }
        });

        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = table.getSelectedRow();
                txtName.setText(model.getValueAt(row, 1).toString());
                txtRoll.setText(model.getValueAt(row, 2).toString());
                txtEmail.setText(model.getValueAt(row, 3).toString());
                txtGPA.setText(model.getValueAt(row, 4).toString());
            }
        });
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/mydbk", "root", "");
    }

    private void loadStudents() {
        model.setRowCount(0);
        try {
            Connection con = getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM students");
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("roll_number"),
                    rs.getString("email"),
                    rs.getDouble("gpa")
                });
            }
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private void addStudent() {
        try {
            Connection con = getConnection();
            String sql = "INSERT INTO students (name, roll_number, email, gpa) VALUES (?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, txtName.getText());
            pst.setString(2, txtRoll.getText());
            pst.setString(3, txtEmail.getText());
            pst.setDouble(4, Double.parseDouble(txtGPA.getText()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Student Added!");
            loadStudents();
            clearFields();
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private void updateStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Please select a student!");
            return;
        }
        try {
            Connection con = getConnection();
            String sql = "UPDATE students SET name=?, roll_number=?, email=?, gpa=? WHERE id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, txtName.getText());
            pst.setString(2, txtRoll.getText());
            pst.setString(3, txtEmail.getText());
            pst.setDouble(4, Double.parseDouble(txtGPA.getText()));
            pst.setInt(5, Integer.parseInt(model.getValueAt(row, 0).toString()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Student Updated!");
            loadStudents();
            clearFields();
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private void deleteStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Please select a student!");
            return;
        }
        try {
            Connection con = getConnection();
            String sql = "DELETE FROM students WHERE id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, Integer.parseInt(model.getValueAt(row, 0).toString()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Student Deleted!");
            loadStudents();
            clearFields();
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private void clearFields() {
        txtName.setText("");
        txtRoll.setText("");
        txtEmail.setText("");
        txtGPA.setText("");
    }
}