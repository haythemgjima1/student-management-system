package com.dbmanager.model;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.dbmanager.util.MetadataUtil;

public class DatabaseMetadataManager {

    private DatabaseConnection dbConnection;

    public DatabaseMetadataManager() {
        dbConnection = DatabaseConnection.getInstance();
    }

    public List<String> getTables() throws SQLException {
        List<String> tables = new ArrayList<>();
        Connection conn = dbConnection.getConnection();
        DatabaseMetaData metaData = conn.getMetaData();
        
        // Query for all tables in the current catalog
        try (ResultSet rs = metaData.getTables(conn.getCatalog(), null, "%", new String[]{"TABLE"})) {
            while (rs.next()) {
                tables.add(rs.getString("TABLE_NAME"));
            }
        }
        
        return tables;
    }
    

    public List<Map<String, Object>> getColumns(String tableName) throws SQLException {
        List<Map<String, Object>> columns = new ArrayList<>();
        Connection conn = dbConnection.getConnection();
        DatabaseMetaData metaData = conn.getMetaData();
        

        try (ResultSet rs = metaData.getColumns(conn.getCatalog(), null, tableName, "%")) {
            while (rs.next()) {
                Map<String, Object> column = MetadataUtil.extractColumnMetadata(rs);
                columns.add(column);
            }
        }
        
        return columns;
    }
    public List<Map<String, Object>> getRelationships() throws SQLException {
        List<Map<String, Object>> relationships = new ArrayList<>();
        Connection conn = dbConnection.getConnection();
        DatabaseMetaData metaData = conn.getMetaData();
        
        List<String> tables = getTables();
        
        for (String table : tables) {
            try (ResultSet rs = metaData.getImportedKeys(conn.getCatalog(), null, table)) {
                while (rs.next()) {
                    // Extract relationship metadata into a map using utility method
                    Map<String, Object> relationship = MetadataUtil.extractRelationshipMetadata(rs);
                    relationships.add(relationship);
                }
            }
        }
        
        return relationships;
    }
    

    public List<Map<String, Object>> getConstraints(String tableName) throws SQLException {
        List<Map<String, Object>> constraints = new ArrayList<>();
        Connection conn = dbConnection.getConnection();
        DatabaseMetaData metaData = conn.getMetaData();
        
        try (ResultSet rs = metaData.getPrimaryKeys(conn.getCatalog(), null, tableName)) {
            while (rs.next()) {
                // Create a map to store primary key constraint information
                Map<String, Object> constraint = new HashMap<>();
                constraint.put("type", "PRIMARY KEY");
                constraint.put("column", rs.getString("COLUMN_NAME"));
                constraint.put("name", rs.getString("PK_NAME"));
                constraints.add(constraint);
            }
        }
        
        try (ResultSet rs = metaData.getImportedKeys(conn.getCatalog(), null, tableName)) {
            while (rs.next()) {
                // Create a map to store foreign key constraint information
                Map<String, Object> constraint = new HashMap<>();
                constraint.put("type", "FOREIGN KEY");
                constraint.put("column", rs.getString("FKCOLUMN_NAME"));
                constraint.put("referenced_table", rs.getString("PKTABLE_NAME"));
                constraint.put("referenced_column", rs.getString("PKCOLUMN_NAME"));
                constraint.put("name", rs.getString("FK_NAME"));
                constraints.add(constraint);
            }
        }
        
        return constraints;
    }
    

    public Map<String, Object> getDatabaseSchema() throws SQLException {
        Map<String, Object> schema = new HashMap<>();
        
        List<String> tables = getTables();
        
        Map<String, List<Map<String, Object>>> tableDetails = new HashMap<>();
        for (String table : tables) {
            List<Map<String, Object>> columns = getColumns(table);
            tableDetails.put(table, columns);
        }
        
        schema.put("tables", tableDetails);
        schema.put("relationships", getRelationships());
        
        return schema;
    }
}