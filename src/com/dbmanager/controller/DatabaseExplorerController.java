package com.dbmanager.controller;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.dbmanager.model.DatabaseMetadataManager;


public class DatabaseExplorerController {
    private DatabaseMetadataManager metadataManager;

    public DatabaseExplorerController() {
        metadataManager = new DatabaseMetadataManager();
    }

    public List<String> loadTables() throws SQLException {
        return metadataManager.getTables();
    }
    public ResultSet loadTableContent(String tableName) throws SQLException {
        return null;
    }

    public List<Map<String, Object>> loadRelationships() throws SQLException {
        return metadataManager.getRelationships();
    }
    public List<Map<String, Object>> loadConstraints(String tableName) throws SQLException {
        return metadataManager.getConstraints(tableName);
    }

    public Map<String, Object> loadDatabaseSchema() throws SQLException {
        return metadataManager.getDatabaseSchema();
    }
    

    public List<Map<String, Object>> loadTableColumns(String tableName) throws SQLException {
        return metadataManager.getColumns(tableName);
    }
}