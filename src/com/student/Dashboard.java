package com.student;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame {

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Dashboard frame = new Dashboard();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Dashboard() {
        setTitle("Student Course Management System - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 400);
        setLocationRelativeTo(null);

        JPanel contentPane = new JPanel();
        contentPane.setLayout(null);
        contentPane.setBackground(new Color(52, 73, 94));
        setContentPane(contentPane);

        JLabel lblTitle = new JLabel("Student Course Management System");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setBounds(120, 20, 400, 35);
        contentPane.add(lblTitle);

        JButton btnStudents = new JButton("Student Management");
        btnStudents.setFont(new Font("Arial", Font.BOLD, 14));
        btnStudents.setBounds(50, 100, 220, 60);
        btnStudents.setBackground(new Color(41, 128, 185));
        btnStudents.setForeground(Color.WHITE);
        contentPane.add(btnStudents);

        JButton btnCourses = new JButton("Course Management");
        btnCourses.setFont(new Font("Arial", Font.BOLD, 14));
        btnCourses.setBounds(320, 100, 220, 60);
        btnCourses.setBackground(new Color(39, 174, 96));
        btnCourses.setForeground(Color.WHITE);
        contentPane.add(btnCourses);

        JButton btnEnrollment = new JButton("Enrollment Management");
        btnEnrollment.setFont(new Font("Arial", Font.BOLD, 14));
        btnEnrollment.setBounds(50, 200, 220, 60);
        btnEnrollment.setBackground(new Color(142, 68, 173));
        btnEnrollment.setForeground(Color.WHITE);
        contentPane.add(btnEnrollment);

        JButton btnReports = new JButton("Reports");
        btnReports.setFont(new Font("Arial", Font.BOLD, 14));
        btnReports.setBounds(320, 200, 220, 60);
        btnReports.setBackground(new Color(211, 84, 0));
        btnReports.setForeground(Color.WHITE);
        contentPane.add(btnReports);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setFont(new Font("Arial", Font.BOLD, 12));
        btnLogout.setBounds(250, 300, 100, 35);
        btnLogout.setBackground(new Color(192, 57, 43));
        btnLogout.setForeground(Color.WHITE);
        contentPane.add(btnLogout);

        btnStudents.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                StudentForm sf = new StudentForm();
                sf.setVisible(true);
            }
        });

        btnCourses.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                CourseForm cf = new CourseForm();
                cf.setVisible(true);
            }
        });

        btnReports.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ReportsForm rf = new ReportsForm();
                rf.setVisible(true);
            }
        });

        btnEnrollment.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                EnrollmentForm ef = new EnrollmentForm();
                ef.setVisible(true);
            }
        });

        btnLogout.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                LoginForm login = new LoginForm();
                login.setVisible(true);
            }
        });
    }
}