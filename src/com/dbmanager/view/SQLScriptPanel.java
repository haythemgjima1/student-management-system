package com.dbmanager.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JToolBar;
import javax.swing.filechooser.FileNameExtensionFilter;

import com.dbmanager.controller.SQLScriptController;

public class SQLScriptPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private JTextArea scriptTextArea;
    private JButton loadButton;
    private JButton saveButton;
    private JButton executeButton;
    private JButton validateButton;
    private JTextArea resultsTextArea;
    
    private SQLScriptController controller;
    
    public SQLScriptPanel(SQLScriptController controller) {
        this.controller = controller;
        setupUI();
    }
    
    public void setupUI() {
        setLayout(new BorderLayout());
        
        scriptTextArea = new JTextArea();
        scriptTextArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        JScrollPane scriptScrollPane = new JScrollPane(scriptTextArea);
        scriptScrollPane.setPreferredSize(new Dimension(600, 300));
        
        resultsTextArea = new JTextArea();
        resultsTextArea.setEditable(false);
        JScrollPane resultsScrollPane = new JScrollPane(resultsTextArea);
        resultsScrollPane.setPreferredSize(new Dimension(600, 150));
        
        JToolBar toolbar = new JToolBar();
        toolbar.setFloatable(false);
        
        loadButton = new JButton("Load Script");
        saveButton = new JButton("Save Script");
        executeButton = new JButton("Execute Script");
        validateButton = new JButton("Validate Script");
        
        toolbar.add(loadButton);
        toolbar.add(saveButton);
        toolbar.addSeparator();
        toolbar.add(executeButton);
        toolbar.add(validateButton);
        
        add(toolbar, BorderLayout.NORTH);
        add(scriptScrollPane, BorderLayout.CENTER);
        add(resultsScrollPane, BorderLayout.SOUTH);
        
        setupEventListeners();
    }
    
    private void setupEventListeners() {
        loadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setFileFilter(new FileNameExtensionFilter("SQL Files", "sql"));
                int result = fileChooser.showOpenDialog(SQLScriptPanel.this);
                
                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    String script = controller.loadScriptFromFile(selectedFile);
                    scriptTextArea.setText(script);
                }
            }
        });
        
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setFileFilter(new FileNameExtensionFilter("SQL Files", "sql"));
                int result = fileChooser.showSaveDialog(SQLScriptPanel.this);
                
                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    if (!selectedFile.getName().toLowerCase().endsWith(".sql")) {
                        selectedFile = new File(selectedFile.getAbsolutePath() + ".sql");
                    }
                    controller.saveScriptToFile(scriptTextArea.getText(), selectedFile);
                }
            }
        });
        
        executeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String script = scriptTextArea.getText();
                String result = controller.executeScript(script);
                resultsTextArea.setText(result);
            }
        });
        
        validateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String script = scriptTextArea.getText();
                boolean isValid = controller.validateScript(script);
                
                if (isValid) {
                    resultsTextArea.setText("SQL script is valid!");
                } else {
                    resultsTextArea.setText("SQL script is invalid! Please check the syntax.");
                }
            }
        });
    }
    
    public void displayExecutionResults(String results) {
        resultsTextArea.setText(results);
    }
} 