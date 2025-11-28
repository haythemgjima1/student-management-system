package com.dbmanager.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;

import com.dbmanager.model.DatabaseConnection;
import com.dbmanager.view.DatabaseConnectionDialog;
import com.dbmanager.view.UMLDatabasePanel;

public class MainController implements ActionListener {
    private JFrame mainFrame;
    private UMLDatabaseController umlDatabaseController;
    
    public MainController() {
        umlDatabaseController = new UMLDatabaseController();
    }
    
    public void setMainFrame(JFrame frame) {
        this.mainFrame = frame;
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        switch (command) {
            case "New":
                handleNew();
                break;
            case "Open":
                handleOpen();
                break;
            case "Save":
                handleSave();
                break;
            case "Exit":
                handleExit();
                break;
            case "Connect":
                handleConnect();
                break;
            case "Generate":
                handleGenerate();
                break;
            case "Diagram":
                handleDiagram();
                break;
            case "About":
                handleAbout();
                break;
        }
    }
    
    private void handleNew() {
    }
    
    private void handleOpen() {
    }
    
    private void handleSave() {
    }
    
    private void handleExit() {
        System.exit(0);
    }
    
    private void handleConnect() {
        connectToDatabase();
    }
    
    private void handleGenerate() {
    }
    
    private void handleDiagram() {
    }
    
    private void handleAbout() {
        JOptionPane.showMessageDialog(null,
            "Database Manager\nVersion 1.0\n\n" +
            "A tool for managing databases and generating code.",
            "About",
            JOptionPane.INFORMATION_MESSAGE);
    }

    public void connectToDatabase() {
        DatabaseConnectionDialog dialog = new DatabaseConnectionDialog(mainFrame);
        dialog.setVisible(true);
        if (dialog.isConnected()) {
            String host = dialog.getHost();
            String port = dialog.getPort();
            String database = dialog.getDatabase();
            String username = dialog.getUsername();
            String password = dialog.getPassword();
            String url = String.format("jdbc:mysql://%s:%s/%s", host, port, database);
            DatabaseConnection dbConnection = DatabaseConnection.getInstance();
            if (dbConnection.connect(url, username, password)) {
                JOptionPane.showMessageDialog(mainFrame,
                    "Successfully connected to the database!",
                    "Connection Successful",
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(mainFrame,
                    "Database '" + database + "' not found. Please check if the database exists in phpMyAdmin.",
                    "Database Not Found",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public void generateClasses() {
    }
    
    public void generateDiagram() {
    }
}