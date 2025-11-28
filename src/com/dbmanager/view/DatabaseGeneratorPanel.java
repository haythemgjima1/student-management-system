package com.dbmanager.view;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JToolBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import com.dbmanager.controller.DatabaseGeneratorController;

public class DatabaseGeneratorPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private DatabaseGeneratorController controller;
    private JTextArea schemaArea;
    
    public DatabaseGeneratorPanel(DatabaseGeneratorController controller) {
        this.controller = controller;
        setupUI();
    }
    
    private void setupUI() {
        setLayout(new BorderLayout());
        
        JToolBar toolbar = new JToolBar();
        toolbar.setFloatable(false);
        
        JButton generateButton = new JButton("Generate Database");
        generateButton.addActionListener(e -> {
            try {
                String diagram = controller.generateTextDatabaseDiagram();
                schemaArea.setText(diagram);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        toolbar.add(generateButton);
        
        schemaArea = new JTextArea();
        schemaArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(schemaArea);
        
        add(toolbar, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
} 