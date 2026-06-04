package com.student;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ReportsForm extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public ReportsForm() {
        setTitle("Reports");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 700, 500);
        setLocationRelativeTo(null);

        JPanel contentPane = new JPanel();
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitle = new JLabel("Reports");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitle.setBounds(300, 10, 100, 30);
        contentPane.add(lblTitle);

        JButton btnTopper = new JButton("Top Student (Highest GPA)");
        btnTopper.setBounds(20, 50, 220, 35);
        btnTopper.setBackground(new Color(41, 128, 185));
        btnTopper.setForeground(Color.WHITE);
        contentPane.add(btnTopper);

        JButton btnProbation = new JButton("Academic Probation (GPA < 2.0)");
        btnProbation.setBounds(250, 50, 250, 35);
        btnProbation.setBackground(new Color(192, 57, 43));
        btnProbation.setForeground(Color.WHITE);
        contentPane.add(btnProbation);

        JButton btnEnrollments = new JButton("Course Enrollments");
        btnEnrollments.setBounds(510, 50, 170, 35);
        btnEnrollments.setBackground(new Color(39, 174, 96));
        btnEnrollments.setForeground(Color.WHITE);
        contentPane.add(btnEnrollments);
        JButton btnBack = new JButton("Back");
        btnBack.setBounds(20, 95, 80, 30);
        btnBack.setBackground(new Color(52, 73, 94));
        btnBack.setForeground(Color.WHITE);
        contentPane.add(btnBack);

        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        model = new DefaultTableModel();
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 100, 650, 350);
        contentPane.add(scrollPane);

        btnTopper.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showTopper();
            }
        });

        btnProbation.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showProbation();
            }
        });

        btnEnrollments.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showEnrollments();
            }
        });
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/mydbk", "root", "");
    }

    private void showTopper() {
        model.setRowCount(0);
        model.setColumnCount(0);
        model.addColumn("Name");
        model.addColumn("Roll No");
        model.addColumn("GPA");
        try {
            Connection con = getConnection();
            ResultSet rs = con.createStatement().executeQuery(
                "SELECT name, roll_number, gpa FROM students ORDER BY gpa DESC LIMIT 1");
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("name"),
                    rs.getString("roll_number"),
                    rs.getDouble("gpa")
                });
            }
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private void showProbation() {
        model.setRowCount(0);
        model.setColumnCount(0);
        model.addColumn("Name");
        model.addColumn("Roll No");
        model.addColumn("GPA");
        try {
            Connection con = getConnection();
            ResultSet rs = con.createStatement().executeQuery(
                "SELECT name, roll_number, gpa FROM students WHERE gpa < 2.0");
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("name"),
                    rs.getString("roll_number"),
                    rs.getDouble("gpa")
                });
            }
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private void showEnrollments() {
        model.setRowCount(0);
        model.setColumnCount(0);
        model.addColumn("Course");
        model.addColumn("Total Students");
        try {
            Connection con = getConnection();
            ResultSet rs = con.createStatement().executeQuery(
                "SELECT c.title, COUNT(e.id) as total FROM courses c " +
                "LEFT JOIN enrollments e ON c.id = e.course_id GROUP BY c.id");
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("title"),
                    rs.getInt("total")
                });
            }
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
}