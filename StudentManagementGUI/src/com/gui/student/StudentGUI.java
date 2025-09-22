package com.gui.student;

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class StudentGUI {

    // DB Connection
    static final String URL = "jdbc:mysql://localhost:3306/student_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) {
        JFrame frame = new JFrame("Student Management");
        frame.setSize(400, 350);
        frame.setLayout(null);

        // Labels
        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(30, 30, 100, 25);
        frame.add(lblName);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(30, 70, 100, 25);
        frame.add(lblEmail);

        // Text Fields
        JTextField txtName = new JTextField();
        txtName.setBounds(130, 30, 200, 25);
        frame.add(txtName);

        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(130, 70, 200, 25);
        frame.add(txtEmail);

        // Buttons
        JButton btnInsert = new JButton("Insert");
        btnInsert.setBounds(30, 120, 90, 30);
        frame.add(btnInsert);

        JButton btnView = new JButton("View");
        btnView.setBounds(140, 120, 90, 30);
        frame.add(btnView);

        JButton btnDelete = new JButton("Delete by Name");
        btnDelete.setBounds(240, 120, 130, 30);
        frame.add(btnDelete);

        JTextArea textArea = new JTextArea();
        textArea.setBounds(30, 170, 320, 100);
        frame.add(textArea);

        // Insert Button Action
        btnInsert.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = txtName.getText();
                String email = txtEmail.getText();
                try {
                    Connection con = DriverManager.getConnection(URL, USER, PASS);
                    String sql = "INSERT INTO student(name, email) VALUES (?, ?)";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, name);
                    pst.setString(2, email);
                    pst.executeUpdate();
                    JOptionPane.showMessageDialog(frame, "Student Added!");
                    con.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        // View Button Action
        btnView.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Connection con = DriverManager.getConnection(URL, USER, PASS);
                    Statement stmt = con.createStatement();
                    ResultSet rs = stmt.executeQuery("SELECT * FROM student");
                    StringBuilder sb = new StringBuilder();
                    while (rs.next()) {
                        sb.append("ID: ").append(rs.getInt("id"))
                          .append(", Name: ").append(rs.getString("name"))
                          .append(", Email: ").append(rs.getString("email")).append("\n");
                    }
                    textArea.setText(sb.toString());
                    con.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        // Delete Button Action
        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nameToDelete = txtName.getText();
                try {
                    Connection con = DriverManager.getConnection(URL, USER, PASS);
                    String sql = "DELETE FROM student WHERE name = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, nameToDelete);
                    int rows = pst.executeUpdate();
                    JOptionPane.showMessageDialog(frame, rows + " student(s) deleted.");
                    con.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
