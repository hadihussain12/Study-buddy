package gui;

import service.UserAuthService;

import javax.swing.*;
import java.awt.*;

public class LoginGUI extends JFrame {

    public LoginGUI() {
        setTitle("Study Buddy – Login / Sign Up");
        setSize(500, 400);
        setLocationRelativeTo(null); // Center on screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(240, 240, 240));
        setLayout(null); // We'll use manual layout for control

        // 🔹 Title
        JLabel titleLabel = new JLabel("🔐 Welcome to Study Buddy");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setBounds(120, 30, 300, 30);
        titleLabel.setForeground(new Color(60, 60, 60));
        add(titleLabel);


        // 🔸 Username
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(80, 90, 100, 25);
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        add(usernameLabel);

        JTextField usernameField = new JTextField();
        usernameField.setBounds(180, 90, 200, 30);
        add(usernameField);

        // 🔸 Password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(80, 140, 100, 25);
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        add(passwordLabel);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(180, 140, 200, 30);
        add(passwordField);

        // 🔹 Login Button
        JButton loginButton = new JButton("Login");
        loginButton.setBounds(100, 200, 120, 35);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.WHITE);
        add(loginButton);

        // 🔹 Sign Up Button
        JButton signupButton = new JButton("Sign Up");
        signupButton.setBounds(250, 200, 120, 35);
        signupButton.setFont(new Font("Arial", Font.BOLD, 14));
        signupButton.setBackground(new Color(100, 100, 100));
        signupButton.setForeground(Color.WHITE);
        add(signupButton);

        // 🔺 Status Message
        JLabel messageLabel = new JLabel("");
        messageLabel.setBounds(100, 260, 300, 25);
        messageLabel.setFont(new Font("Arial", Font.ITALIC, 13));
        messageLabel.setForeground(Color.RED);
        add(messageLabel);

        // ✅ Login logic
        loginButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if (UserAuthService.login(username, password)) {
                messageLabel.setText("Login successful!");
                dispose(); // Close this window
                new ChatBotGUI(username); // Open chatbot
            } else {
                messageLabel.setText("Invalid username or password.");
            }
        });

        // ✅ Sign Up logic
        signupButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                messageLabel.setText("Please enter both fields.");
                return;
            }

            if (UserAuthService.register(username, password)) {
                messageLabel.setText("Sign-up successful! You can now log in.");
            } else {
                messageLabel.setText("Username already exists.");
            }
        });

        setVisible(true); // Show the window
    }
}
