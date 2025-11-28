package com.dbmanager.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.dbmanager.model.DatabaseMetadataManager;
import com.dbmanager.util.EntityGenerator;
import com.dbmanager.util.CodeGenerator;

public class EntityGeneratorController {
    private DatabaseMetadataManager metadataManager;
    private EntityGenerator entityGenerator;
    private CodeGenerator codeGenerator;
    
    public EntityGeneratorController() {
        metadataManager = new DatabaseMetadataManager();
        entityGenerator = new EntityGenerator();
        codeGenerator = new CodeGenerator();
    }
    
    public Map<String, Object> loadDatabaseSchema() throws SQLException {
        return metadataManager.getDatabaseSchema();
    }
    
    public Map<String, String> generateEntities(String outputDir) throws SQLException, IOException {
        Map<String, Object> schema = metadataManager.getDatabaseSchema();
        @SuppressWarnings("unchecked")
        Map<String, List<Map<String, Object>>> tables = (Map<String, List<Map<String, Object>>>) schema.get("tables");
        Map<String, String> generatedFiles = new java.util.HashMap<>();
        for (Map.Entry<String, List<Map<String, Object>>> entry : tables.entrySet()) {
            String tableName = entry.getKey();
            List<Map<String, Object>> columns = entry.getValue();
            String filePath = entityGenerator.generateEntity(tableName, columns, outputDir);
            generatedFiles.put(tableName, filePath);
        }
        return generatedFiles;
    }
    
    public void customizeEntityGeneration(Map<String, EntityOptions> options) {
        // Apply customization options to entity generation
    }
    
    public String previewGeneratedEntity(String tableName) {
        try {
            Map<String, Object> schema = metadataManager.getDatabaseSchema();
            @SuppressWarnings("unchecked")
            Map<String, List<Map<String, Object>>> tables = 
                (Map<String, List<Map<String, Object>>>) schema.get("tables");
            
            if (tables.containsKey(tableName)) {
                List<Map<String, Object>> columns = tables.get(tableName);
                return codeGenerator.generateClassPreview(tableName, columns);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return "Error generating preview";
    }
    
    public static class EntityOptions {
        private boolean generateGetters;
        private boolean generateSetters;
        private boolean generateConstructors;
        private boolean generateToString;
        private boolean generateEquals;
        private boolean generateHashCode;
        
        public EntityOptions() {
            this.generateGetters = true;
            this.generateSetters = true;
            this.generateConstructors = true;
            this.generateToString = true;
            this.generateEquals = true;
            this.generateHashCode = true;
        }
        
        // Getters and setters
        public boolean isGenerateGetters() { return generateGetters; }
        public void setGenerateGetters(boolean generateGetters) { this.generateGetters = generateGetters; }
        
        public boolean isGenerateSetters() { return generateSetters; }
        public void setGenerateSetters(boolean generateSetters) { this.generateSetters = generateSetters; }
        
        public boolean isGenerateConstructors() { return generateConstructors; }
        public void setGenerateConstructors(boolean generateConstructors) { this.generateConstructors = generateConstructors; }
        
        public boolean isGenerateToString() { return generateToString; }
        public void setGenerateToString(boolean generateToString) { this.generateToString = generateToString; }
        
        public boolean isGenerateEquals() { return generateEquals; }
        public void setGenerateEquals(boolean generateEquals) { this.generateEquals = generateEquals; }
        
        public boolean isGenerateHashCode() { return generateHashCode; }
        public void setGenerateHashCode(boolean generateHashCode) { this.generateHashCode = generateHashCode; }
    }
} 