package gui;

import service.ChatBot;
import service.LearnService;

import javax.swing.*;
import java.awt.*;

public class ChatBotGUI extends JFrame {
    private JTextField inputField;
    private JButton askButton;
    private JButton helpfulButton;
    private JButton notHelpfulButton;
    private boolean isDarkMode = false;
    private Color lightBg = new Color(230, 230, 230);
    private Color darkBg = new Color(45, 45, 45);
    private Color lightText = Color.BLACK;
    private Color darkText = Color.WHITE;
    private String lastQuestion = "";
    private String lastAnswer = "";

    public ChatBotGUI(String username) {
        setTitle("Study Buddy – Science ChatBot 🤖");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 🢑 Welcome label
        JLabel welcomeLabel = new JLabel("👋 Welcome, " + username + "! Ask me a science question.");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        welcomeLabel.setForeground(new Color(50, 50, 50));

        // 🔽 Subject filter dropdown (optional - placeholder)
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(lightBg);
        topPanel.add(welcomeLabel, BorderLayout.NORTH);

        // 🌗 Dark Mode Toggle
        JCheckBox darkModeToggle = new JCheckBox("🌙 Dark Mode");
        darkModeToggle.setBackground(lightBg);
        darkModeToggle.setFont(new Font("Arial", Font.PLAIN, 14));
        topPanel.add(darkModeToggle, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // 💬 Chat area
        JTextArea chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setBackground(Color.WHITE);
        chatArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(chatArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(scrollPane, BorderLayout.CENTER);

        // 🔘 Bottom input + feedback panel
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        bottomPanel.setBackground(new Color(240, 240, 240));

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 16));
        inputField.setBackground(Color.WHITE);
        inputField.setForeground(Color.BLACK);
        inputField.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
        bottomPanel.add(inputField, BorderLayout.CENTER);

        askButton = new JButton("Ask 🤔");
        askButton.setFont(new Font("Arial", Font.BOLD, 16));
        askButton.setBackground(new Color(100, 100, 100));
        askButton.setForeground(Color.WHITE);
        askButton.setFocusPainted(false);
        askButton.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80)));
        bottomPanel.add(askButton, BorderLayout.EAST);

        // 🔁 Feedback panel
        JPanel feedbackPanel = new JPanel();
        feedbackPanel.setBackground(new Color(240, 240, 240));
        helpfulButton = new JButton("Helpful 👍");
        notHelpfulButton = new JButton("Not Helpful 👎");
        helpfulButton.setVisible(false);
        notHelpfulButton.setVisible(false);
        feedbackPanel.add(helpfulButton);
        feedbackPanel.add(notHelpfulButton);

        JPanel inputAndFeedbackPanel = new JPanel(new BorderLayout());
        inputAndFeedbackPanel.add(bottomPanel, BorderLayout.NORTH);
        inputAndFeedbackPanel.add(feedbackPanel, BorderLayout.SOUTH);
        add(inputAndFeedbackPanel, BorderLayout.SOUTH);

        // 🌓 Toggle theme when checkbox is clicked
        darkModeToggle.addActionListener(e -> {
            isDarkMode = darkModeToggle.isSelected();
            Color bg = isDarkMode ? darkBg : lightBg;
            Color fg = isDarkMode ? darkText : lightText;

            getContentPane().setBackground(bg);
            chatArea.setBackground(isDarkMode ? new Color(60, 60, 60) : Color.WHITE);
            chatArea.setForeground(fg);
            inputField.setBackground(isDarkMode ? new Color(70, 70, 70) : Color.WHITE);
            inputField.setForeground(fg);
            welcomeLabel.setForeground(fg);
            topPanel.setBackground(bg);
            bottomPanel.setBackground(bg);
            feedbackPanel.setBackground(bg);
            darkModeToggle.setBackground(bg);

            helpfulButton.setBackground(isDarkMode ? new Color(80, 80, 80) : new Color(200, 255, 200));
            helpfulButton.setForeground(fg);
            notHelpfulButton.setBackground(isDarkMode ? new Color(100, 80, 80) : new Color(255, 200, 200));
            notHelpfulButton.setForeground(fg);
        });

        // 🔁 Ask logic
        askButton.addActionListener(e -> {
            String userInput = inputField.getText().trim().toLowerCase();

            if (!userInput.isEmpty()) {
                chatArea.append("🧑 You: " + userInput + "\n");
                String botReply = ChatBot.getResponse(userInput);
                chatArea.append("🤖 Bot: " + botReply + "\n\n");

                lastQuestion = userInput;
                lastAnswer = botReply;

                helpfulButton.setVisible(true);
                notHelpfulButton.setVisible(true);

                inputField.setText("");

                if (botReply.equals("I'm still learning. You can teach me!")) {
                    String answer = JOptionPane.showInputDialog(
                            ChatBotGUI.this,
                            "I don't know that yet. Teach me please!"
                    );

                    if (answer != null && !answer.trim().isEmpty()) {
                        LearnService.learnNewAnswer(userInput, answer.trim());
                        chatArea.append("🤖 Bot: Thanks! I've learned it.\n\n");
                    }
                }
            }
        });

        // ✅ Show window
        setVisible(true);
    }
}
