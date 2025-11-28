package com.dbmanager.util;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EntityGenerator {
    private final CodeGenerator codeGenerator;
    
    public EntityGenerator() {
        this.codeGenerator = new CodeGenerator();
    }
    
    public Map<String, String> generateEntities(List<Map<String, Object>> tables, String outputDir) throws IOException {
        Map<String, String> generatedFiles = new HashMap<>();
        
        for (Map<String, Object> table : tables) {
            String tableName = (String) table.get("TABLE_NAME");
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> columns = (List<Map<String, Object>>) table.get("COLUMNS");
            
            String className = formatClassName(tableName);
            String code = codeGenerator.generateClassPreview(className, columns);
            
            String filePath = outputDir + File.separator + className + ".java";
            FileUtil.writeFile(code, filePath);
            
            generatedFiles.put(tableName, filePath);
        }
        
        return generatedFiles;
    }
    
    public String generateEntityPreview(String tableName, List<Map<String, Object>> columns) {
        String className = formatClassName(tableName);
        return codeGenerator.generateClassPreview(className, columns);
    }
    
    public void customizeEntity(String tableName, String outputDir, Map<String, Object> options) throws IOException {
        String className = formatClassName(tableName);
        String filePath = outputDir + File.separator + className + ".java";
        
        String currentCode = FileUtil.readFile(filePath);
        String modifiedCode = applyCustomizations(currentCode, options);
        
        FileUtil.writeFile(modifiedCode, filePath);
    }
    
    public String generateEntity(String tableName, List<Map<String, Object>> columns, String outputDir) throws IOException {
        String className = formatClassName(tableName);
        String code = codeGenerator.generateClassPreview(className, columns);
        String filePath = outputDir + File.separator + className + ".java";
        FileUtil.writeFile(code, filePath);
        return filePath;
    }
    
    private String formatClassName(String tableName) {
        // Convert snake_case to PascalCase
        StringBuilder className = new StringBuilder();
        boolean capitalizeNext = true;
        
        for (char c : tableName.toCharArray()) {
            if (c == '_') {
                capitalizeNext = true;
            } else if (capitalizeNext) {
                className.append(Character.toUpperCase(c));
                capitalizeNext = false;
            } else {
                className.append(Character.toLowerCase(c));
            }
        }
        
        return className.toString();
    }
    
    private String applyCustomizations(String code, Map<String, Object> options) {
        StringBuilder modifiedCode = new StringBuilder(code);
        
        if (Boolean.TRUE.equals(options.get("addGetters"))) {
        }
        
        if (Boolean.TRUE.equals(options.get("addSetters"))) {
        }
        
        if (Boolean.TRUE.equals(options.get("addConstructors"))) {
            // Implementation for adding constructors
        }
        
        if (Boolean.TRUE.equals(options.get("addToString"))) {
        }
        
        if (Boolean.TRUE.equals(options.get("addEqualsAndHashCode"))) {
        }
        
        return modifiedCode.toString();
    }
} 