package com.dbmanager.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JToolBar;
import javax.swing.table.DefaultTableModel;

import com.dbmanager.controller.EntityGeneratorController;

public class EntityGeneratorPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private JTable schemaTable;
    private JTextArea previewArea;
    private JButton generateButton;
    
    private EntityGeneratorController controller;
    
    public EntityGeneratorPanel(EntityGeneratorController controller) {
        this.controller = controller;
        setupUI();
    }
    
    private void setupUI() {
        setLayout(new BorderLayout());
        
        // Create toolbar
        JToolBar toolbar = new JToolBar();
        toolbar.setFloatable(false);
        
        generateButton = new JButton("Generate");
        
        toolbar.add(generateButton);
        
        // Create schema table
        schemaTable = new JTable();
        JScrollPane tableScrollPane = new JScrollPane(schemaTable);
        tableScrollPane.setPreferredSize(new Dimension(600, 200));
        
        // Create preview area
        previewArea = new JTextArea();
        previewArea.setEditable(false);
        previewArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
        JScrollPane previewScrollPane = new JScrollPane(previewArea);
        
        // Create split pane
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
            tableScrollPane, previewScrollPane);
        splitPane.setDividerLocation(200);
        
        // Add components
        add(toolbar, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);
        
        setupEventListeners();
    }
    
    private void setupEventListeners() {
        generateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                int result = fileChooser.showSaveDialog(EntityGeneratorPanel.this);
                
                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedDir = fileChooser.getSelectedFile();
                    try {
                        Map<String, String> generatedFiles = controller.generateEntities(selectedDir.getAbsolutePath());
                        displayGeneratedFiles(generatedFiles);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            }
        });
    }
    
    public void displaySchema(Map<String, List<Map<String, Object>>> schema) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Table");
        model.addColumn("Columns");
        model.addColumn("Relationships");
        
        for (Map.Entry<String, List<Map<String, Object>>> entry : schema.entrySet()) {
            String tableName = entry.getKey();
            List<Map<String, Object>> columns = entry.getValue();
            
            model.addRow(new Object[]{
                tableName,
                columns.size(),
                "View"
            });
        }
        
        schemaTable.setModel(model);
    }
    
    public void displayGenerationOptions() {
        // Display generation options dialog
    }
    
    public void displayGeneratedFiles(Map<String, String> files) {
        StringBuilder sb = new StringBuilder();
        sb.append("Generated files:\n\n");
        
        for (Map.Entry<String, String> entry : files.entrySet()) {
            sb.append(entry.getKey()).append(" -> ").append(entry.getValue()).append("\n");
        }
        
        previewArea.setText(sb.toString());
    }
    private String formatClassName(String tableName) {
        StringBuilder className = new StringBuilder();
        boolean capitalizeNext = true;
        for (char c : tableName.toCharArray()) {
            if (c == '_') {
                capitalizeNext = true;
            } else if (capitalizeNext) {
                className.append(Character.toUpperCase(c));
                capitalizeNext = false;
            } else {
                className.append(Character.toLowerCase(c));
            }
        }
        return className.toString();
    }
} 