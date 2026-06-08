/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.project04;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/**
 *
 * @author Hp
 */

public class TrainManagementSystem extends JFrame implements ActionListener {

    // ================= USERS =================
    static class User {
        String name, username, password;

        User(String name, String username, String password) {
            this.name = name;
            this.username = username;
            this.password = password;
        }
    }
    
    
    // ================= ARRAYLISTS =================
    ArrayList<User> users = new ArrayList<>();
    ArrayList<Train> trains = new ArrayList<>();
    ArrayList<Customer> customers = new ArrayList<>();
    ArrayList<Employee> employees = new ArrayList<>();

    // ================= LOGIN COMPONENTS =================
    JTextField loginUsername;
    JPasswordField loginPassword;
    JButton loginBtn, signupBtn;

    public TrainManagementSystem() {

        setTitle("Train Management System");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        showLoginPage();

        setVisible(true);
    }

    // ================= LOGIN PAGE =================
    public void showLoginPage() {

        getContentPane().removeAll();

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        panel.setBackground(new Color(220, 240, 255));

        JLabel title = new JLabel("LOGIN PAGE");
        title.setFont(new Font("Arial", Font.BOLD, 22));

        loginUsername = new JTextField();
        loginPassword = new JPasswordField();

        loginBtn = new JButton("Login");
        signupBtn = new JButton("Signup");

        loginBtn.addActionListener(this);
        signupBtn.addActionListener(this);

        panel.add(new JLabel(""));
        panel.add(title);

        panel.add(new JLabel("Username:"));
        panel.add(loginUsername);

        panel.add(new JLabel("Password:"));
        panel.add(loginPassword);

        panel.add(loginBtn);
        panel.add(signupBtn);

        add(panel);

        revalidate();
        repaint();
    }

    // ================= SIGNUP PAGE =================
    public void showSignupPage() {

        JFrame signupFrame = new JFrame("Signup");
        signupFrame.setSize(400, 350);
        signupFrame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(240, 255, 240));

        JTextField nameField = new JTextField();
        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();
        JPasswordField confirmField = new JPasswordField();

        JButton createBtn = new JButton("Create Account");

        panel.add(new JLabel("Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Username:"));
        panel.add(userField);

        panel.add(new JLabel("Password:"));
        panel.add(passField);

        panel.add(new JLabel("Confirm Password:"));
        panel.add(confirmField);

        panel.add(new JLabel(""));
        panel.add(createBtn);

        signupFrame.add(panel);

        createBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String name = nameField.getText();
                String username = userField.getText();
                String password = new String(passField.getPassword());
                String confirm = new String(confirmField.getPassword());

                if (!password.equals(confirm)) {
                    JOptionPane.showMessageDialog(signupFrame,
                            "Passwords do not match!");
                    return;
                }

                users.add(new User(name, username, password));

                JOptionPane.showMessageDialog(signupFrame,
                        "Account Created Successfully!");

                signupFrame.dispose();
            }
        });

        signupFrame.setVisible(true);
    }

    // ================= MAIN MENU =================
    public void showMainMenu() {

        getContentPane().removeAll();

        JPanel panel = new JPanel(new GridLayout(4, 1, 20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        panel.setBackground(new Color(255, 250, 205));

        JLabel title = new JLabel("TRAIN MANAGEMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JButton trainBtn = new JButton("Train");
        JButton customerBtn = new JButton("Customer");
        JButton employeeBtn = new JButton("Employee");

        trainBtn.addActionListener(e -> openTrainWindow());
        customerBtn.addActionListener(e -> openCustomerWindow());
        employeeBtn.addActionListener(e -> openEmployeeWindow());

        panel.add(title);
        panel.add(trainBtn);
        panel.add(customerBtn);
        panel.add(employeeBtn);

        add(panel);

        revalidate();
        repaint();
    }

    // ================= TRAIN WINDOW =================
    public void openTrainWindow() {

        JFrame frame = new JFrame("Train Management");
        frame.setSize(600, 500);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField routeField = new JTextField();

        JTextArea area = new JTextArea();
        JScrollPane scroll = new JScrollPane(area);

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton viewBtn = new JButton("View");

        panel.add(new JLabel("Train ID"));
        panel.add(idField);

        panel.add(new JLabel("Train Name"));
        panel.add(nameField);

        panel.add(new JLabel("Route"));
        panel.add(routeField);

        panel.add(addBtn);
        panel.add(updateBtn);

        panel.add(deleteBtn);
        panel.add(viewBtn);

        panel.add(scroll);

        frame.add(panel);

        // ADD
        addBtn.addActionListener(e -> {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            String route = routeField.getText();

            trains.add(new Train(id, name, route));

            JOptionPane.showMessageDialog(frame, "Train Added!");
        });

        // VIEW
        viewBtn.addActionListener(e -> {
            area.setText("");

            for (Train t : trains) {
                area.append(t + "\n");
            }
        });

        // DELETE
        deleteBtn.addActionListener(e -> {

            int id = Integer.parseInt(idField.getText());

            trains.removeIf(t -> t.id == id);

            JOptionPane.showMessageDialog(frame, "Train Deleted!");
        });

        // UPDATE
        updateBtn.addActionListener(e -> {

            int id = Integer.parseInt(idField.getText());

            for (Train t : trains) {

                if (t.id == id) {

                    t.name = nameField.getText();
                    t.route = routeField.getText();

                    JOptionPane.showMessageDialog(frame,
                            "Train Updated!");
                }
            }
        });

        frame.setVisible(true);
    }

    // ================= CUSTOMER WINDOW =================
    public void openCustomerWindow() {

        JFrame frame = new JFrame("Customer Management");
        frame.setSize(600, 500);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField cityField = new JTextField();

        JTextArea area = new JTextArea();
        JScrollPane scroll = new JScrollPane(area);

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton viewBtn = new JButton("View");

        panel.add(new JLabel("Customer ID"));
        panel.add(idField);

        panel.add(new JLabel("Customer Name"));
        panel.add(nameField);

        panel.add(new JLabel("City"));
        panel.add(cityField);

        panel.add(addBtn);
        panel.add(updateBtn);

        panel.add(deleteBtn);
        panel.add(viewBtn);

        panel.add(scroll);

        frame.add(panel);

        // ADD
        addBtn.addActionListener(e -> {

            customers.add(new Customer(
                    Integer.parseInt(idField.getText()),
                    nameField.getText(),
                    cityField.getText()));

            JOptionPane.showMessageDialog(frame,
                    "Customer Added!");
        });

        // VIEW
        viewBtn.addActionListener(e -> {

            area.setText("");

            for (Customer c : customers) {
                area.append(c + "\n");
            }
        });

        // DELETE
        deleteBtn.addActionListener(e -> {

            int id = Integer.parseInt(idField.getText());

            customers.removeIf(c -> c.id == id);

            JOptionPane.showMessageDialog(frame,
                    "Customer Deleted!");
        });

        // UPDATE
        updateBtn.addActionListener(e -> {

            int id = Integer.parseInt(idField.getText());

            for (Customer c : customers) {

                if (c.id == id) {

                    c.name = nameField.getText();
                    c.city = cityField.getText();

                    JOptionPane.showMessageDialog(frame,
                            "Customer Updated!");
                }
            }
        });

        frame.setVisible(true);
    }

    // ================= EMPLOYEE WINDOW =================
    public void openEmployeeWindow() {

        JFrame frame = new JFrame("Employee Management");
        frame.setSize(600, 500);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField roleField = new JTextField();

        JTextArea area = new JTextArea();
        JScrollPane scroll = new JScrollPane(area);

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton viewBtn = new JButton("View");

        panel.add(new JLabel("Employee ID"));
        panel.add(idField);

        panel.add(new JLabel("Employee Name"));
        panel.add(nameField);

        panel.add(new JLabel("Role"));
        panel.add(roleField);

        panel.add(addBtn);
        panel.add(updateBtn);

        panel.add(deleteBtn);
        panel.add(viewBtn);

        panel.add(scroll);

        frame.add(panel);

        // ADD
        addBtn.addActionListener(e -> {

            employees.add(new Employee(
                    Integer.parseInt(idField.getText()),
                    nameField.getText(),
                    roleField.getText()));

            JOptionPane.showMessageDialog(frame,
                    "Employee Added!");
        });

        // VIEW
        viewBtn.addActionListener(e -> {

            area.setText("");

            for (Employee emp : employees) {
                area.append(emp + "\n");
            }
        });

        // DELETE
        deleteBtn.addActionListener(e -> {

            int id = Integer.parseInt(idField.getText());

            employees.removeIf(emp -> emp.id == id);

            JOptionPane.showMessageDialog(frame,
                    "Employee Deleted!");
        });

        // UPDATE
        updateBtn.addActionListener(e -> {

            int id = Integer.parseInt(idField.getText());

            for (Employee emp : employees) {

                if (emp.id == id) {

                    emp.name = nameField.getText();
                    emp.role = roleField.getText();

                    JOptionPane.showMessageDialog(frame,
                            "Employee Updated!");
                }
            }
        });

        frame.setVisible(true);
    }

    // ================= ACTION PERFORMED =================
    public void actionPerformed(ActionEvent e) {

        // LOGIN
        if (e.getSource() == loginBtn) {

            String username = loginUsername.getText();
            String password = new String(loginPassword.getPassword());

            boolean found = false;

            for (User u : users) {

                if (u.username.equals(username)
                        && u.password.equals(password)) {

                    found = true;
                    break;
                }
            }

            if (found) {

                JOptionPane.showMessageDialog(this,
                        "Login Successful!");

                showMainMenu();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Credentials!");
            }
        }

        // SIGNUP
        if (e.getSource() == signupBtn) {
            showSignupPage();
        }
    }

    // ================= MAIN METHOD =================
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new TrainManagementSystem();
        });
    }
}

