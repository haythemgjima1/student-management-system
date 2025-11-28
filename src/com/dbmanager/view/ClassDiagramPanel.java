package com.dbmanager.view;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JToolBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import com.dbmanager.controller.ClassDiagramController;

public class ClassDiagramPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private ClassDiagramController controller;
    private JTextArea diagramArea;
    
    public ClassDiagramPanel(ClassDiagramController controller) {
        this.controller = controller;
        setupUI();
    }
    
    private void setupUI() {
        setLayout(new BorderLayout());
        
        JToolBar toolbar = new JToolBar();
        toolbar.setFloatable(false);
        
        JButton generateButton = new JButton("Generate Diagram");
        generateButton.addActionListener(e -> {
            try {
                String diagram = controller.generateTextClassDiagram();
                diagramArea.setText(diagram);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        toolbar.add(generateButton);
        
        add(toolbar, BorderLayout.NORTH);
        diagramArea = new JTextArea();
        diagramArea.setEditable(false);
        add(new JScrollPane(diagramArea), BorderLayout.CENTER);
    }
} 