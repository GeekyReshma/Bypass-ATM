package com.bypass.atm.ui;

import com.bypass.atm.service.ATMService;
import com.bypass.atm.model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * ATM Login Frame
 * Main entry point for the ATM application
 */
public class ATMLoginFrame extends JFrame {
    private JTextField accountField;
    private JButton loginButton;
    private JLabel statusLabel;
    private ATMService atmService;

    public ATMLoginFrame() {
        atmService = new ATMService();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Bypass ATM Access System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel with gradient background effect
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        mainPanel.setBackground(new Color(240, 248, 255));

        // Header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(240, 248, 255));
        JLabel titleLabel = new JLabel("Bypass ATM Access System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(25, 25, 112));
        headerPanel.add(titleLabel);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Account number label
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel accountLabel = new JLabel("Account Number:");
        accountLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        formPanel.add(accountLabel, gbc);

        // Account number field
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        accountField = new JTextField(20);
        accountField.setFont(new Font("Arial", Font.PLAIN, 14));
        accountField.setPreferredSize(new Dimension(200, 30));
        formPanel.add(accountField, gbc);

        // Login button
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        loginButton.setPreferredSize(new Dimension(150, 40));
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.addActionListener(new LoginButtonListener());
        formPanel.add(loginButton, gbc);

        // Status label
        gbc.gridy = 2;
        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        statusLabel.setForeground(Color.RED);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        formPanel.add(statusLabel, gbc);

        // Info panel
        JPanel infoPanel = new JPanel();
        infoPanel.setBackground(new Color(240, 248, 255));
        infoPanel.setBorder(BorderFactory.createTitledBorder("System Information"));
        JTextArea infoText = new JTextArea(
            "This ATM system allows PIN-less withdrawals\n" +
            "with explicit owner permission.\n" +
            "Please enter your account number to continue."
        );
        infoText.setFont(new Font("Arial", Font.PLAIN, 12));
        infoText.setBackground(new Color(240, 248, 255));
        infoText.setEditable(false);
        infoPanel.add(infoText);

        // Add components to main panel
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(infoPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Enable Enter key to trigger login
        accountField.addActionListener(e -> loginButton.doClick());
    }

    private class LoginButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String accountNumber = accountField.getText().trim();

            if (accountNumber.isEmpty()) {
                statusLabel.setText("Please enter your account number.");
                return;
            }

            // Authenticate user
            User user = atmService.authenticateUser(accountNumber);

            if (user != null) {
                statusLabel.setText("Login successful!");
                statusLabel.setForeground(new Color(0, 128, 0));
                
                // Open main ATM frame
                SwingUtilities.invokeLater(() -> {
                    dispose();
                    new ATMMainFrame(user, atmService).setVisible(true);
                });
            } else {
                statusLabel.setText("Invalid account number. Please try again.");
                statusLabel.setForeground(Color.RED);
                accountField.setText("");
                accountField.requestFocus();
            }
        }
    }

    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new ATMLoginFrame().setVisible(true);
        });
    }
}

