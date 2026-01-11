package com.bypass.atm.ui;

import com.bypass.atm.model.Transaction;
import com.bypass.atm.model.User;
import com.bypass.atm.service.ATMService;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * Main ATM Frame
 * Provides balance check, withdrawal, and transaction history features
 */
public class ATMMainFrame extends JFrame {
    private User currentUser;
    private ATMService atmService;
    private JLabel balanceLabel;
    private JLabel userInfoLabel;
    private JTextArea statusArea;

    public ATMMainFrame(User user, ATMService service) {
        this.currentUser = user;
        this.atmService = service;
        initializeUI();
        refreshBalance();
    }

    private void initializeUI() {
        setTitle("Bypass ATM Access System - Main Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 600);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(240, 248, 255));

        // Header panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(240, 248, 255));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        userInfoLabel = new JLabel("Welcome, " + currentUser.getName());
        userInfoLabel.setFont(new Font("Arial", Font.BOLD, 18));
        userInfoLabel.setForeground(new Color(25, 25, 112));
        headerPanel.add(userInfoLabel, BorderLayout.WEST);

        JLabel accountLabel = new JLabel("Account: " + currentUser.getAccountNumber());
        accountLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        headerPanel.add(accountLabel, BorderLayout.EAST);

        // Balance panel
        JPanel balancePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        balancePanel.setBackground(new Color(240, 248, 255));
        balancePanel.setBorder(BorderFactory.createTitledBorder("Account Balance"));
        
        balanceLabel = new JLabel("$0.00");
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 32));
        balanceLabel.setForeground(new Color(0, 100, 0));
        balancePanel.add(balanceLabel);

        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        buttonPanel.setBackground(new Color(240, 248, 255));

        // Check Balance button
        JButton balanceButton = createStyledButton("Check Balance");
        balanceButton.addActionListener(e -> refreshBalance());
        buttonPanel.add(balanceButton);

        // Withdraw button
        JButton withdrawButton = createStyledButton("Withdraw");
        withdrawButton.addActionListener(e -> openWithdrawDialog());
        buttonPanel.add(withdrawButton);

        // Transaction History button
        JButton historyButton = createStyledButton("Transaction History");
        historyButton.addActionListener(e -> showTransactionHistory());
        buttonPanel.add(historyButton);

        // Exit button
        JButton exitButton = createStyledButton("Exit");
        exitButton.setBackground(new Color(220, 20, 60));
        exitButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Confirm Exit",
                JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new ATMLoginFrame().setVisible(true);
            }
        });
        buttonPanel.add(exitButton);

        // Status area
        statusArea = new JTextArea(8, 50);
        statusArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        statusArea.setEditable(false);
        statusArea.setBackground(Color.WHITE);
        statusArea.setBorder(BorderFactory.createTitledBorder("Status Messages"));
        JScrollPane scrollPane = new JScrollPane(statusArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        // Add components to main panel
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(balancePanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        mainPanel.add(scrollPane, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(150, 50));
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        return button;
    }

    private void refreshBalance() {
        double balance = atmService.getBalance(currentUser.getAccountNumber());
        if (balance >= 0) {
            balanceLabel.setText("$" + String.format("%.2f", balance));
            currentUser.setBalance(balance);
            appendStatus("Balance refreshed: $" + String.format("%.2f", balance));
        } else {
            appendStatus("ERROR: Failed to retrieve balance.");
        }
    }

    private void openWithdrawDialog() {
        JDialog withdrawDialog = new JDialog(this, "Withdraw Money", true);
        withdrawDialog.setSize(400, 250);
        withdrawDialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Amount label
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Withdrawal Amount ($):"), gbc);

        // Amount field
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JTextField amountField = new JTextField(15);
        panel.add(amountField, gbc);

        // Info label
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        JLabel infoLabel = new JLabel("<html><body style='width: 300px;'>" +
            "Note: Withdrawal requires active permission from account owner.</body></html>");
        infoLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        infoLabel.setForeground(new Color(128, 128, 128));
        panel.add(infoLabel, gbc);

        // Buttons
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        JButton withdrawButton = new JButton("Withdraw");
        withdrawButton.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText().trim());
                if (amount <= 0) {
                    JOptionPane.showMessageDialog(withdrawDialog, "Amount must be greater than zero.", 
                        "Invalid Amount", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String result = atmService.processWithdrawal(currentUser.getAccountNumber(), amount);
                appendStatus(result);
                
                if (result.startsWith("SUCCESS")) {
                    withdrawDialog.dispose();
                    refreshBalance();
                    JOptionPane.showMessageDialog(this, result, "Withdrawal Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(withdrawDialog, result, "Withdrawal Failed", 
                        JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(withdrawDialog, "Please enter a valid amount.", 
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> withdrawDialog.dispose());

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(withdrawButton);
        buttonPanel.add(cancelButton);
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);

        withdrawDialog.add(panel);
        withdrawDialog.setVisible(true);
    }

    private void showTransactionHistory() {
        List<Transaction> transactions = atmService.getTransactionHistory(currentUser.getAccountNumber(), 10);
        
        if (transactions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No transaction history found.", 
                "Transaction History", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        JDialog historyDialog = new JDialog(this, "Transaction History", true);
        historyDialog.setSize(700, 400);
        historyDialog.setLocationRelativeTo(this);

        String[] columnNames = {"ID", "Type", "Amount", "Date", "Status", "Description"};
        Object[][] data = new Object[transactions.size()][6];
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        for (int i = 0; i < transactions.size(); i++) {
            Transaction t = transactions.get(i);
            data[i][0] = t.getTransactionId();
            data[i][1] = t.getTransactionType();
            data[i][2] = "$" + String.format("%.2f", t.getAmount());
            data[i][3] = dateFormat.format(t.getTransactionDate());
            data[i][4] = t.getStatus();
            data[i][5] = t.getDescription();
        }

        JTable table = new JTable(data, columnNames);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollPane = new JScrollPane(table);

        historyDialog.add(scrollPane);
        historyDialog.setVisible(true);
    }

    private void appendStatus(String message) {
        statusArea.append("[" + new SimpleDateFormat("HH:mm:ss").format(new java.util.Date()) + "] " + message + "\n");
        statusArea.setCaretPosition(statusArea.getDocument().getLength());
    }
}

