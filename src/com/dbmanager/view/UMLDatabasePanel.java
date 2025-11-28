package com.dbmanager.view;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JToolBar;

import com.dbmanager.controller.UMLDatabaseController;

public class UMLDatabasePanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private UMLDatabaseController controller;
    private JTextArea umlTextArea;
    private JTextArea sqlTextArea;
    private JTextArea resultTextArea;
    
    public UMLDatabasePanel(UMLDatabaseController controller) {
        this.controller = controller;
        setupUI();
    }
    
    private void setupUI() {
        setLayout(new BorderLayout());
        
        JToolBar toolbar = new JToolBar();
        toolbar.setFloatable(false);
        
        JButton generateSQLButton = new JButton("Générer SQL");
        generateSQLButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateSQL();
            }
        });
        toolbar.add(generateSQLButton);
        
        JButton createDBButton = new JButton("Créer DB (Diagramme)");
        createDBButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createDatabase();
            }
        });
        toolbar.add(createDBButton);
        
        add(toolbar, BorderLayout.NORTH);
        
        JSplitPane mainSplitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        mainSplitPane.setResizeWeight(0.5);
        
        JSplitPane upperSplitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        upperSplitPane.setResizeWeight(0.5);
        
        JPanel umlPanel = new JPanel(new BorderLayout());
        umlPanel.add(new JLabel("Code UML (format Mermaid)"), BorderLayout.NORTH);
        umlTextArea = new JTextArea();
        umlTextArea.setRows(15);
        umlPanel.add(new JScrollPane(umlTextArea), BorderLayout.CENTER);
        
        JPanel sqlPanel = new JPanel(new BorderLayout());
        sqlPanel.add(new JLabel("SQL généré"), BorderLayout.NORTH);
        sqlTextArea = new JTextArea();
        sqlTextArea.setEditable(false);
        sqlPanel.add(new JScrollPane(sqlTextArea), BorderLayout.CENTER);
        
        upperSplitPane.setLeftComponent(umlPanel);
        upperSplitPane.setRightComponent(sqlPanel);
        
        JPanel resultPanel = new JPanel(new BorderLayout());
        resultPanel.add(new JLabel("Résultats"), BorderLayout.NORTH);
        resultTextArea = new JTextArea();
        resultTextArea.setEditable(false);
        resultPanel.add(new JScrollPane(resultTextArea), BorderLayout.CENTER);
        
        mainSplitPane.setTopComponent(upperSplitPane);
        mainSplitPane.setBottomComponent(resultPanel);
        
        add(mainSplitPane, BorderLayout.CENTER);
        
        JPanel helpPanel = createHelpPanel();
        add(helpPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createHelpPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        panel.add(new JLabel("<html><b>Comment utiliser :</b></html>"), gbc);
        
        gbc.gridy++;
        panel.add(new JLabel("1. Collez votre code UML au format Mermaid dans la zone de texte 'Code UML'"), gbc);
        
        gbc.gridy++;
        panel.add(new JLabel("2. Cliquez sur 'Générer SQL' pour voir le script SQL correspondant"), gbc);
        
        gbc.gridy++;
        panel.add(new JLabel("3. Cliquez sur 'Créer DB (Diagramme)' pour créer la base de données"), gbc);
        
        gbc.gridy++;
        panel.add(new JLabel("<html><b>Exemple de code UML :</b></html>"), gbc);
        
        gbc.gridy++;
        panel.add(new JLabel("<html><pre>"
                + "classDiagram\n"
                + "  class Utilisateur {\n"
                + "    nom : String\n"
                + "    email : String\n"
                + "  }\n"
                + "  class Produit {\n"
                + "    nom : String\n"
                + "    prix : Double\n"
                + "  }\n"
                + "  Utilisateur \"1\" -- \"*\" Produit : achète\n"
                + "</pre></html>"), gbc);
        
        return panel;
    }
    
    private void generateSQL() {
        String umlCode = umlTextArea.getText().trim();
        
        if (umlCode.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                    "Veuillez saisir un code UML valide.", 
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            String sqlScript = controller.generateSQLFromUML(umlCode);
            sqlTextArea.setText(sqlScript);
            resultTextArea.setText("Script SQL généré avec succès.");
        } catch (Exception e) {
            sqlTextArea.setText("");
            resultTextArea.setText("Erreur lors de la génération du script SQL : " + e.getMessage());
        }
    }
    
    private void createDatabase() {
        String umlCode = umlTextArea.getText().trim();
        
        if (umlCode.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                    "Veuillez saisir un code UML valide.", 
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            String sqlScript = controller.generateSQLFromUML(umlCode);
            sqlTextArea.setText(sqlScript);
            
            int response = JOptionPane.showConfirmDialog(this, 
                    "Êtes-vous sûr de vouloir créer cette base de données ?", 
                    "Confirmation", 
                    JOptionPane.YES_NO_OPTION);
            
            if (response == JOptionPane.YES_OPTION) {
                List<String> results = controller.createDatabaseFromUML(umlCode);
                resultTextArea.setText(String.join("\n", results));
            }
        } catch (SQLException e) {
            resultTextArea.setText("Erreur lors de la création de la base de données : " + e.getMessage());
        } catch (Exception e) {
            resultTextArea.setText("Erreur inattendue : " + e.getMessage());
        }
    }
}