package com.dbmanager.util;

import java.util.List;
import java.util.Map;

public class CodeGenerator {
    
    public String generateClassHeader(String className, List<String> imports) {
        StringBuilder code = new StringBuilder();
        
        // Add package declaration
        code.append("package com.dbmanager.model;\n\n");
        for (String import_ : imports) {
            code.append("import ").append(import_).append(";\n");
        }
        code.append("\n");
        code.append("public class ").append(className).append(" {\n\n");
        
        return code.toString();
    }
    
    public String generateField(String type, String name) {
        return "    private " + type + " " + name + ";\n";
    }
    
    public String generateGetter(String type, String name) {
        String capitalizedName = name.substring(0, 1).toUpperCase() + name.substring(1);
        return "    public " + type + " get" + capitalizedName + "() {\n" +
               "        return " + name + ";\n" +
               "    }\n\n";
    }
    
    public String generateSetter(String type, String name) {
        String capitalizedName = name.substring(0, 1).toUpperCase() + name.substring(1);
        return "    public void set" + capitalizedName + "(" + type + " " + name + ") {\n" +
               "        this." + name + " = " + name + ";\n" +
               "    }\n\n";
    }
    
    public String generateConstructor(String className, List<Map<String, String>> parameters) {
        StringBuilder code = new StringBuilder();
        
        // Constructor declaration
        code.append("    public ").append(className).append("(");
        
        // Parameters
        for (int i = 0; i < parameters.size(); i++) {
            Map<String, String> param = parameters.get(i);
            code.append(param.get("type")).append(" ").append(param.get("name"));
            if (i < parameters.size() - 1) {
                code.append(", ");
            }
        }
        code.append(") {\n");
        
        // Constructor body
        for (Map<String, String> param : parameters) {
            code.append("        this.").append(param.get("name"))
                .append(" = ").append(param.get("name")).append(";\n");
        }
        
        code.append("    }\n\n");
        
        return code.toString();
    }
    
    public String generateToString(String className, List<String> fields) {
        StringBuilder code = new StringBuilder();
        
        code.append("    @Override\n");
        code.append("    public String toString() {\n");
        code.append("        return \"").append(className).append(" [");
        
        for (int i = 0; i < fields.size(); i++) {
            String field = fields.get(i);
            code.append(field).append("=\" + ").append(field);
            if (i < fields.size() - 1) {
                code.append(" + \", ");
            }
        }
        
        code.append(" + \"]\";\n");
        code.append("    }\n\n");
        
        return code.toString();
    }
    
    public String generateEquals(String className, List<String> fields) {
        StringBuilder code = new StringBuilder();
        
        code.append("    @Override\n");
        code.append("    public boolean equals(Object obj) {\n");
        code.append("        if (this == obj) return true;\n");
        code.append("        if (obj == null || getClass() != obj.getClass()) return false;\n\n");
        code.append("        ").append(className).append(" other = (").append(className).append(") obj;\n\n");
        
        for (String field : fields) {
            code.append("        if (").append(field).append(" == null) {\n");
            code.append("            if (other.").append(field).append(" != null) return false;\n");
            code.append("        } else if (!").append(field).append(".equals(other.").append(field).append(")) return false;\n");
        }
        
        code.append("\n        return true;\n");
        code.append("    }\n\n");
        
        return code.toString();
    }
    
    public String generateHashCode(List<String> fields) {
        StringBuilder code = new StringBuilder();
        
        code.append("    @Override\n");
        code.append("    public int hashCode() {\n");
        code.append("        final int prime = 31;\n");
        code.append("        int result = 1;\n\n");
        
        for (String field : fields) {
            code.append("        result = prime * result + ((").append(field).append(" == null) ? 0 : ").append(field).append(".hashCode());\n");
        }
        
        code.append("\n        return result;\n");
        code.append("    }\n\n");
        
        return code.toString();
    }
    
    public String generateClassPreview(String className, List<Map<String, Object>> columns) {
        StringBuilder code = new StringBuilder();
        
        // Class header
        code.append(generateClassHeader(className, List.of("java.io.Serializable")));
        
        // Fields
        for (Map<String, Object> column : columns) {
            String fieldName = formatFieldName((String) column.get("COLUMN_NAME"));
            String fieldType = mapSqlTypeToJava((String) column.get("TYPE_NAME"));
            code.append(generateField(fieldType, fieldName));
        }
        code.append("\n");
        
        // Getters and setters
        for (Map<String, Object> column : columns) {
            String fieldName = formatFieldName((String) column.get("COLUMN_NAME"));
            String fieldType = mapSqlTypeToJava((String) column.get("TYPE_NAME"));
            code.append(generateGetter(fieldType, fieldName));
            code.append(generateSetter(fieldType, fieldName));
        }
        
        // Close class
        code.append("}\n");
        
        return code.toString();
    }
    
    private String formatFieldName(String columnName) {
        // Convert snake_case to camelCase
        StringBuilder fieldName = new StringBuilder();
        boolean capitalizeNext = false;
        
        for (char c : columnName.toCharArray()) {
            if (c == '_') {
                capitalizeNext = true;
            } else if (capitalizeNext) {
                fieldName.append(Character.toUpperCase(c));
                capitalizeNext = false;
            } else {
                fieldName.append(Character.toLowerCase(c));
            }
        }
        
        return fieldName.toString();
    }
    
    private String mapSqlTypeToJava(String sqlType) {
        sqlType = sqlType.toUpperCase();
        
        switch (sqlType) {
            case "VARCHAR":
            case "CHAR":
            case "TEXT":
                return "String";
            case "INT":
            case "INTEGER":
                return "Integer";
            case "BIGINT":
                return "Long";
            case "SMALLINT":
                return "Short";
            case "DECIMAL":
            case "NUMERIC":
                return "java.math.BigDecimal";
            case "FLOAT":
                return "Float";
            case "DOUBLE":
                return "Double";
            case "DATE":
                return "java.sql.Date";
            case "TIME":
                return "java.sql.Time";
            case "TIMESTAMP":
                return "java.sql.Timestamp";
            case "BOOLEAN":
                return "Boolean";
            case "BLOB":
                return "byte[]";
            default:
                return "Object";
        }
    }
} 