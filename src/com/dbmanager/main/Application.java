package com.dbmanager.main;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import com.dbmanager.controller.ClassDiagramController;
import com.dbmanager.controller.DatabaseExplorerController;
import com.dbmanager.controller.DatabaseGeneratorController;
import com.dbmanager.controller.EntityGeneratorController;
import com.dbmanager.controller.MainController;
import com.dbmanager.controller.SQLScriptController;
import com.dbmanager.controller.UMLDatabaseController;
import com.dbmanager.view.ClassDiagramPanel;
import com.dbmanager.view.DatabaseExplorerPanel;
import com.dbmanager.view.DatabaseGeneratorPanel;
import com.dbmanager.view.EntityGeneratorPanel;
import com.dbmanager.view.MainFrame;
import com.dbmanager.view.SQLScriptPanel;
import com.dbmanager.view.UMLDatabasePanel;

public class Application {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (ClassNotFoundException | InstantiationException | 
                         IllegalAccessException | UnsupportedLookAndFeelException e) {
                    e.printStackTrace();
                }
                new Application().initialize();
            }
        });
    }
    
    public void initialize() {
        MainController mainController = new MainController();
        SQLScriptController sqlController = new SQLScriptController();
        DatabaseExplorerController dbExplorerController = new DatabaseExplorerController();
        EntityGeneratorController entityController = new EntityGeneratorController();
        ClassDiagramController diagramController = new ClassDiagramController();
        DatabaseGeneratorController dbGenController = new DatabaseGeneratorController();
        UMLDatabaseController umlDatabaseController = new UMLDatabaseController();
        MainFrame mainFrame = new MainFrame(mainController);
        SQLScriptPanel sqlPanel = new SQLScriptPanel(sqlController);
        DatabaseExplorerPanel dbExplorerPanel = new DatabaseExplorerPanel(dbExplorerController);
        EntityGeneratorPanel entityPanel = new EntityGeneratorPanel(entityController);
        ClassDiagramPanel diagramPanel = new ClassDiagramPanel(diagramController);
        DatabaseGeneratorPanel dbGenPanel = new DatabaseGeneratorPanel(dbGenController);
        UMLDatabasePanel umlDatabasePanel = new UMLDatabasePanel(umlDatabaseController);
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Create DB (SQL Script)", sqlPanel);
        tabbedPane.addTab("View DB", dbExplorerPanel);
        tabbedPane.addTab("Generate Classes", entityPanel);
        tabbedPane.addTab("Class Diagram", diagramPanel);
        tabbedPane.addTab("Create DB (Diagram)", dbGenPanel);
        tabbedPane.addTab("Créer DB depuis UML", umlDatabasePanel);
        mainFrame.add(tabbedPane);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(800, 600);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);
    }
}