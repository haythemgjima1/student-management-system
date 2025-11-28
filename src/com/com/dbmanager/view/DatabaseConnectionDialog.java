package com.dbmanager.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * A dialog window that allows users to enter database connection parameters.
 * This dialog collects host, port, database name, username and password information
 * needed to establish a connection to a database server.
 */
public class DatabaseConnectionDialog extends JDialog {
    /**
     * Text field for entering the database server hostname
     */
    private JTextField hostField;
    
    /**
     * Text field for entering the database server port number
     */
    private JTextField portField;
    
    /**
     * Text field for entering the database name
     */
    private JTextField databaseField;
    
    /**
     * Text field for entering the username for database authentication
     */
    private JTextField usernameField;
    
    /**
     * Secure field for entering the password for database authentication
     */
    private JPasswordField passwordField;
    
    /**
     * Flag indicating whether the user has successfully connected
     */
    private boolean connected = false;
    
    /**
     * Constructor that creates a modal dialog for database connection.
     * 
     * @param parent The parent frame that owns this dialog
     */
    public DatabaseConnectionDialog(Frame parent) {
        super(parent, "Database Connection", true);
        setupUI();
    }
    
    /**
     * Sets up the user interface components of the dialog.
     * Creates and arranges all form fields, labels, and buttons.
     */
    private void setupUI() {
        setLayout(new BorderLayout());
        
        // Create form panel with GridBagLayout for flexible component arrangement
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Add padding around components
        gbc.fill = GridBagConstraints.HORIZONTAL; // Make components fill their cells horizontally
        
        // Host field
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Host:"), gbc);
        
        gbc.gridx = 1;
        hostField = new JTextField("localhost", 20);
        formPanel.add(hostField, gbc);
        
        // Port field
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Port:"), gbc);
        
        gbc.gridx = 1;
        portField = new JTextField("3306", 20);
        formPanel.add(portField, gbc);
        
        // Database field
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Database:"), gbc);
        
        gbc.gridx = 1;
        databaseField = new JTextField("", 20);
        formPanel.add(databaseField, gbc);
        
        // Username field
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Username:"), gbc);
        
        gbc.gridx = 1;
        usernameField = new JTextField("root", 20);
        formPanel.add(usernameField, gbc);
        
        // Password field
        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Password:"), gbc);
        
        gbc.gridx = 1;
        passwordField = new JPasswordField(20);
        formPanel.add(passwordField, gbc);
        
        // Create panel for action buttons at the bottom of the dialog
        JPanel buttonPanel = new JPanel();
        JButton connectButton = new JButton("Connect");
        JButton cancelButton = new JButton("Cancel");
        
        // When Connect button is clicked, set connected flag to true and close dialog
        connectButton.addActionListener(e -> {
            connected = true;
            dispose();
        });
        
        // When Cancel button is clicked, just close the dialog
        cancelButton.addActionListener(e -> dispose());
        
        // Add buttons to the panel
        buttonPanel.add(connectButton);
        buttonPanel.add(cancelButton);
        
        // Add the form panel to the center and button panel to the bottom of the dialog
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Configure dialog properties
        pack(); // Size the dialog to fit its contents
        setLocationRelativeTo(getParent()); // Center dialog relative to parent
        setResizable(false); // Prevent dialog from being resized
    }
    
    public String getHost() {
        return hostField.getText();
    }
    
    public String getPort() {
        return portField.getText();
    }
    
    public String getDatabase() {
        return databaseField.getText();
    }
    
    public String getUsername() {
        return usernameField.getText();
    }
    
    public String getPassword() {
        return new String(passwordField.getPassword());
    }
    
    public boolean isConnected() {
        return connected;
    }
}