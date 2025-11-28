package com.dbmanager.controller;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.dbmanager.model.DatabaseMetadataManager;

public class ClassDiagramController {

    private DatabaseMetadataManager metadataManager;

    public ClassDiagramController() {
        metadataManager = new DatabaseMetadataManager();
    }
    public Map<String, Object> loadDatabaseSchema() throws SQLException {
        return metadataManager.getDatabaseSchema();
    }

    public void generateDiagram(String outputPath) {
        // TODO: Implement diagram generation
    }
    public String generateTextClassDiagram() throws SQLException {
        Map<String, Object> schema = metadataManager.getDatabaseSchema();
        
        @SuppressWarnings("unchecked")
        Map<String, List<Map<String, Object>>> tableDetails = (Map<String, List<Map<String, Object>>>) schema.get("tables");
        
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> relationships = (List<Map<String, Object>>) schema.get("relationships");
        
        StringBuilder sb = new StringBuilder();
        sb.append("classDiagram\n");
        
        for (String table : tableDetails.keySet()) {
            sb.append("class ").append(table).append(" {\n");
            for (Map<String, Object> col : tableDetails.get(table)) {
                sb.append("    ")
                  .append(col.get("COLUMN_NAME"))
                  .append(" : ")
                  .append(col.get("TYPE_NAME"))
                  .append("\n");
            }
            sb.append("}\n\n");
        }
        
        if (relationships != null) {
            for (Map<String, Object> rel : relationships) {
                String pkTable = (String) rel.get("PKTABLE_NAME");
                String fkTable = (String) rel.get("FKTABLE_NAME");
                
                sb.append(pkTable)
                  .append(" \"1\" -- \"*\" ")
                  .append(fkTable)
                  .append(" : has\n");
            }
        }
        
        return sb.toString();
    }
}