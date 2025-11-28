package com.dbmanager.controller;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.dbmanager.model.DatabaseMetadataManager;
import com.dbmanager.model.SQLScriptExecutor;

public class DatabaseGeneratorController {
    private DatabaseMetadataManager metadataManager;
    private SQLScriptExecutor scriptExecutor;
    
    public DatabaseGeneratorController() {
        metadataManager = new DatabaseMetadataManager();
        scriptExecutor = new SQLScriptExecutor();
    }
    
    public Map<String, Object> loadDatabaseSchema() throws SQLException {
        return metadataManager.getDatabaseSchema();
    }
    
    public void generateDatabase(String outputPath) throws SQLException {
        Map<String, Object> schema = loadDatabaseSchema();
        String script = generateScriptFromSchema(schema);
        scriptExecutor.executeScript(script);
    }
    
    private String generateScriptFromSchema(Map<String, Object> schema) {
        return "";
    }
    
    public String generateTextDatabaseDiagram() throws SQLException {
        Map<String, Object> schema = loadDatabaseSchema();
        @SuppressWarnings("unchecked")
        Map<String, List<Map<String, Object>>> tableDetails = (Map<String, List<Map<String, Object>>>) schema.get("tables");
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> relationships = (List<Map<String, Object>>) schema.get("relationships");
        StringBuilder sb = new StringBuilder();
        sb.append("erDiagram\n");
        for (String table : tableDetails.keySet()) {
            sb.append(table.toUpperCase()).append(" {\n");
            for (Map<String, Object> col : tableDetails.get(table)) {
                sb.append("    ")
                  .append(col.get("TYPE_NAME"))
                  .append(" ")
                  .append(col.get("COLUMN_NAME"))
                  .append("\n");
            }
            sb.append("}\n\n");
        }
        if (relationships != null && !relationships.isEmpty()) {
            for (Map<String, Object> rel : relationships) {
                String pkTable = ((String) rel.get("PKTABLE_NAME")).toUpperCase();
                String fkTable = ((String) rel.get("FKTABLE_NAME")).toUpperCase();
                sb.append(pkTable)
                  .append(" ||--|{ ")
                  .append(fkTable)
                  .append(" : has\n");
            }
        }
        return sb.toString();
    }
} 