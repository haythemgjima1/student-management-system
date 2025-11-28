package com.dbmanager.view;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JToolBar;
import javax.swing.JButton;
import javax.swing.JSeparator;

import com.dbmanager.controller.MainController;

public class MainFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    private MainController controller;

    public MainFrame(MainController controller) {
        this.controller = controller;
        controller.setMainFrame(this); // Establish bidirectional relationship
        setupUI();
    }

    private void setupUI() {
        setTitle("Database Manager");
        setupToolbar();
    }



    private void setupToolbar() {
        JToolBar toolbar = new JToolBar();
        toolbar.setFloatable(false);

        JButton connectButton = new JButton("Connect");
        connectButton.addActionListener(e -> controller.connectToDatabase());

        toolbar.add(connectButton);
        
        add(toolbar, java.awt.BorderLayout.NORTH);
    }
}