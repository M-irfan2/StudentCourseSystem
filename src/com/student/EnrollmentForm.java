package com.student;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class EnrollmentForm extends JFrame {

    private JComboBox<String> cmbStudent, cmbCourse;
    private JTable table;
    private DefaultTableModel model;

    public EnrollmentForm() {
        setTitle("Enrollment Management");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 700, 500);
        setLocationRelativeTo(null);

        JPanel contentPane = new JPanel();
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblStudent = new JLabel("Student:");
        lblStudent.setBounds(20, 20, 80, 25);
        contentPane.add(lblStudent);

        cmbStudent = new JComboBox<>();
        cmbStudent.setBounds(100, 20, 200, 25);
        contentPane.add(cmbStudent);

        JLabel lblCourse = new JLabel("Course:");
        lblCourse.setBounds(320, 20, 80, 25);
        contentPane.add(lblCourse);

        cmbCourse = new JComboBox<>();
        cmbCourse.setBounds(400, 20, 200, 25);
        contentPane.add(cmbCourse);

        JButton btnEnroll = new JButton("Enroll");
        btnEnroll.setBounds(20, 60, 100, 30);
        btnEnroll.setBackground(new Color(39, 174, 96));
        btnEnroll.setForeground(Color.WHITE);
        contentPane.add(btnEnroll);

        JButton btnDelete = new JButton("Remove");
        btnDelete.setBounds(130, 60, 100, 30);
        btnDelete.setBackground(new Color(192, 57, 43));
        btnDelete.setForeground(Color.WHITE);
        contentPane.add(btnDelete);
        JButton btnBack = new JButton("Back");
        btnBack.setBounds(240, 60, 80, 30);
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
        model.addColumn("Student Name");
        model.addColumn("Course Title");

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 110, 650, 350);
        contentPane.add(scrollPane);

        loadStudents();
        loadCourses();
        loadEnrollments();

        btnEnroll.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                enrollStudent();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                removeEnrollment();
            }
        });
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/mydbk", "root", "");
    }

    private void loadStudents() {
        try {
            Connection con = getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT id, name FROM students");
            while (rs.next()) {
                cmbStudent.addItem(rs.getInt("id") + " - " + rs.getString("name"));
            }
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private void loadCourses() {
        try {
            Connection con = getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT id, title FROM courses");
            while (rs.next()) {
                cmbCourse.addItem(rs.getInt("id") + " - " + rs.getString("title"));
            }
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private void loadEnrollments() {
        model.setRowCount(0);
        try {
            Connection con = getConnection();
            String sql = "SELECT e.id, s.name, c.title FROM enrollments e " +
                        "JOIN students s ON e.student_id = s.id " +
                        "JOIN courses c ON e.course_id = c.id";
            ResultSet rs = con.createStatement().executeQuery(sql);
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("title")
                });
            }
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private void enrollStudent() {
        try {
            String studentItem = cmbStudent.getSelectedItem().toString();
            String courseItem = cmbCourse.getSelectedItem().toString();
            int studentId = Integer.parseInt(studentItem.split(" - ")[0]);
            int courseId = Integer.parseInt(courseItem.split(" - ")[0]);

            Connection con = getConnection();
            String sql = "INSERT INTO enrollments (student_id, course_id) VALUES (?,?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, studentId);
            pst.setInt(2, courseId);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Student Enrolled!");
            loadEnrollments();
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    private void removeEnrollment() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Please select an enrollment!");
            return;
        }
        try {
            Connection con = getConnection();
            String sql = "DELETE FROM enrollments WHERE id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, Integer.parseInt(model.getValueAt(row, 0).toString()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Enrollment Removed!");
            loadEnrollments();
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
}