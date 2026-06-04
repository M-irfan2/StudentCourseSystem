package com.student;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class CourseForm extends JFrame {

    private JTextField txtCode, txtTitle, txtCredits;
    private JTable table;
    private DefaultTableModel model;

    public CourseForm() {
        setTitle("Course Management");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 700, 500);
        setLocationRelativeTo(null);

        JPanel contentPane = new JPanel();
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblCode = new JLabel("Course Code:");
        lblCode.setBounds(20, 20, 100, 25);
        contentPane.add(lblCode);

        txtCode = new JTextField();
        txtCode.setBounds(130, 20, 150, 25);
        contentPane.add(txtCode);

        JLabel lblTitle = new JLabel("Title:");
        lblTitle.setBounds(300, 20, 80, 25);
        contentPane.add(lblTitle);

        txtTitle = new JTextField();
        txtTitle.setBounds(380, 20, 150, 25);
        contentPane.add(txtTitle);

        JLabel lblCredits = new JLabel("Credit Hours:");
        lblCredits.setBounds(20, 60, 100, 25);
        contentPane.add(lblCredits);

        txtCredits = new JTextField();
        txtCredits.setBounds(130, 60, 150, 25);
        contentPane.add(txtCredits);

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
        model.addColumn("Course Code");
        model.addColumn("Title");
        model.addColumn("Credit Hours");

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 150, 650, 300);
        contentPane.add(scrollPane);

        loadCourses();

        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addCourse();
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateCourse();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteCourse();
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
                txtCode.setText(model.getValueAt(row, 1).toString());
                txtTitle.setText(model.getValueAt(row, 2).toString());
                txtCredits.setText(model.getValueAt(row, 3).toString());
            }
        });
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/mydbk", "root", "");
    }

    private void loadCourses() {
        model.setRowCount(0);
        try {
            Connection con = getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM courses");
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("course_code"),
                    rs.getString("title"),
                    rs.getInt("credit_hours")
                });
            }
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private void addCourse() {
        try {
            Connection con = getConnection();
            String sql = "INSERT INTO courses (course_code, title, credit_hours) VALUES (?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, txtCode.getText());
            pst.setString(2, txtTitle.getText());
            pst.setInt(3, Integer.parseInt(txtCredits.getText()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Course Added!");
            loadCourses();
            clearFields();
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private void updateCourse() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Please select a course!");
            return;
        }
        try {
            Connection con = getConnection();
            String sql = "UPDATE courses SET course_code=?, title=?, credit_hours=? WHERE id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, txtCode.getText());
            pst.setString(2, txtTitle.getText());
            pst.setInt(3, Integer.parseInt(txtCredits.getText()));
            pst.setInt(4, Integer.parseInt(model.getValueAt(row, 0).toString()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Course Updated!");
            loadCourses();
            clearFields();
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private void deleteCourse() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Please select a course!");
            return;
        }
        try {
            Connection con = getConnection();
            String sql = "DELETE FROM courses WHERE id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, Integer.parseInt(model.getValueAt(row, 0).toString()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Course Deleted!");
            loadCourses();
            clearFields();
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private void clearFields() {
        txtCode.setText("");
        txtTitle.setText("");
        txtCredits.setText("");
    }
}