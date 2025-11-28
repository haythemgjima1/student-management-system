package com.dbmanager.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.table.DefaultTableModel;

import com.dbmanager.controller.DatabaseExplorerController;

public class DatabaseExplorerPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTree databaseTree;

    private JTable contentTable;

    private JButton refreshButton;
    private JButton exportButton;

    private DatabaseExplorerController controller;
    

    public DatabaseExplorerPanel(DatabaseExplorerController controller) {
        this.controller = controller;
        setupUI();
    }

    private void setupUI() {
        setLayout(new BorderLayout());
        
        // Create toolbar with action buttons at the top of the panel
        JPanel toolbar = new JPanel();
        refreshButton = new JButton("Refresh");
        exportButton = new JButton("Export");
        
        toolbar.add(refreshButton);
        toolbar.add(exportButton);
        
        // Create database tree with a root node labeled "Database"
        databaseTree = new JTree(new DefaultMutableTreeNode("Database"));
        JScrollPane treeScrollPane = new JScrollPane(databaseTree);
        treeScrollPane.setPreferredSize(new Dimension(200, 0)); // Set width for tree panel
        
        // Create content table to display database data
        contentTable = new JTable();
        JScrollPane tableScrollPane = new JScrollPane(contentTable);
        
        // Create split pane to divide tree and table views
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
            treeScrollPane, tableScrollPane);
        splitPane.setDividerLocation(200); // Set initial divider position
        
        // Add components to the panel
        add(toolbar, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);
        
        // Setup event listeners for user interactions
        setupEventListeners();
    }

    private void setupEventListeners() {
        // Add action listener to refresh button to update database structure
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshDatabaseStructure();
            }
        });
        
        // Add action listener to export button (currently a placeholder)
        exportButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Handle export functionality (not implemented yet)
            }
        });
        
        // Add selection listener to the tree to display table content when a leaf node is selected
        databaseTree.addTreeSelectionListener(e -> {
            // Get the selected node from the tree
            DefaultMutableTreeNode node = (DefaultMutableTreeNode)
                databaseTree.getLastSelectedPathComponent();
            
            // If nothing is selected, do nothing
            if (node == null) return;
            
            // Get the name of the selected node
            String nodeName = node.getUserObject().toString();
            // If it's a leaf node (table), display its content
            if (node.isLeaf()) {
                displayTableContent(nodeName);
            }
        });
    }

    private void refreshDatabaseStructure() {
        try {
            List<String> tables = controller.loadTables();
            DefaultMutableTreeNode root = (DefaultMutableTreeNode) databaseTree.getModel().getRoot();
            root.removeAllChildren();
            
            for (String table : tables) {
                root.add(new DefaultMutableTreeNode(table));
            }
            
            ((DefaultTreeModel) databaseTree.getModel()).reload();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void displayTableContent(String tableName) {
        try {
            // Fetch columns for the table
            List<Map<String, Object>> columns = controller.loadTableColumns(tableName);
            // Prepare table model
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("Column Name");
            model.addColumn("Type");
            model.addColumn("Size");
            model.addColumn("Nullable");
            model.addColumn("Default");
            for (Map<String, Object> col : columns) {
                model.addRow(new Object[] {
                    col.get("COLUMN_NAME"),
                    col.get("TYPE_NAME"),
                    col.get("COLUMN_SIZE"),
                    ((int)col.get("NULLABLE") == 1 ? "YES" : "NO"),
                    col.get("COLUMN_DEF")
                });
            }
            contentTable.setModel(model);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void displayTables(List<String> tables) {
        DefaultMutableTreeNode root = (DefaultMutableTreeNode) databaseTree.getModel().getRoot();
        root.removeAllChildren();
        
        for (String table : tables) {
            root.add(new DefaultMutableTreeNode(table));
        }
        
        ((DefaultTreeModel) databaseTree.getModel()).reload();
    }
    
    public void displayTableContent(String tableName, ResultSet data) {
    }
    
    public void displayRelationships(List<Map<String, Object>> relationships) {
    }
    
    public void displayConstraints(List<Map<String, Object>> constraints) {
    }
}