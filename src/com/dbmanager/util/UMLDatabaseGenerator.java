package com.dbmanager.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UMLDatabaseGenerator {
    
    public static String generateSQLFromUML(String umlCode) {
        StringBuilder sqlScript = new StringBuilder();
        
        Map<String, List<Attribute>> classes = parseClasses(umlCode);
        
        List<Relationship> relationships = parseRelationships(umlCode);
        
        for (String className : classes.keySet()) {
            sqlScript.append(generateCreateTableStatement(className, classes.get(className)));
            sqlScript.append("\n\n");
        }
        
        for (Relationship rel : relationships) {
            sqlScript.append(generateForeignKeyStatement(rel));
            sqlScript.append("\n\n");
        }
        
        return sqlScript.toString();
    }
    
    private static Map<String, List<Attribute>> parseClasses(String umlCode) {
        Map<String, List<Attribute>> classes = new HashMap<>();
        
        Pattern classPattern = Pattern.compile("class\\s+([\\w]+)\\s*\\{([^\\}]*)\\}", Pattern.DOTALL);
        Matcher classMatcher = classPattern.matcher(umlCode);
        
        while (classMatcher.find()) {
            String className = classMatcher.group(1).trim();
            String attributesBlock = classMatcher.group(2).trim();
            
            List<Attribute> attributes = new ArrayList<>();
            boolean hasPrimaryKey = false;
            
            String[] lines = attributesBlock.split("\\n");
            for (String line : lines) {
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split(":");
                    if (parts.length >= 2) {
                        String attrName = parts[0].trim();
                        String attrTypeWithAnnotations = parts[1].trim();
                        
                        boolean isPrimaryKey = attrTypeWithAnnotations.toLowerCase().contains("pk") || 
                                             attrName.equalsIgnoreCase("id");
                        
                        String cleanType = attrTypeWithAnnotations.replaceAll("\\s*\\bPK\\b\\s*", "").trim();
                        String attrType = mapUMLTypeToSQL(cleanType);
                        
                        if (isPrimaryKey) {
                            hasPrimaryKey = true;
                            attributes.add(new Attribute(attrName, attrType, true, true));
                        } else {
                            attributes.add(new Attribute(attrName, attrType, false, false));
                        }
                    }
                }
            }
            
            if (!hasPrimaryKey) {
                attributes.add(0, new Attribute("id", "INT", true, true));
            }
            
            classes.put(className, attributes);
        }
        
        return classes;
    }
    
    private static List<Relationship> parseRelationships(String umlCode) {
        List<Relationship> relationships = new ArrayList<>();
        
        Pattern relPattern = Pattern.compile("([\\w]+)\\s+\"([^\"]+)\"\\s+--\\s+\"([^\"]+)\"\\s+([\\w]+)(?:\\s*:\\s*([^\\n]*))?");
        Matcher relMatcher = relPattern.matcher(umlCode);
        
        while (relMatcher.find()) {
            String sourceClass = relMatcher.group(1).trim();
            String sourceCardinality = relMatcher.group(2).trim();
            String targetCardinality = relMatcher.group(3).trim();
            String targetClass = relMatcher.group(4).trim();
            String relationName = relMatcher.groupCount() >= 5 && relMatcher.group(5) != null ? 
                                 relMatcher.group(5).trim() : "";
            
            if (targetCardinality.equals("*") || targetCardinality.equals("0..*")) {
                relationships.add(new Relationship(sourceClass, targetClass, "one-to-many", relationName));
            } else if (sourceCardinality.equals("*") || sourceCardinality.equals("0..*")) {
                relationships.add(new Relationship(targetClass, sourceClass, "many-to-one", relationName));
            } else if (sourceCardinality.equals("1") && targetCardinality.equals("1")) {
                relationships.add(new Relationship(sourceClass, targetClass, "one-to-one", relationName));
            } else {
                relationships.add(new Relationship(sourceClass, targetClass, "many-to-many", relationName));
            }
        }
        
        return relationships;
    }
    
    private static String generateCreateTableStatement(String className, List<Attribute> attributes) {
        StringBuilder sql = new StringBuilder();
        List<String> primaryKeys = new ArrayList<>();
        
        sql.append("CREATE TABLE ").append(className).append(" (\n");
        
        for (int i = 0; i < attributes.size(); i++) {
            Attribute attr = attributes.get(i);
            
            sql.append("    ").append(attr.name).append(" ").append(attr.type);
            
            if (attr.autoIncrement) {
                sql.append(" AUTO_INCREMENT");
            }
            
            if (attr.primaryKey) {
                primaryKeys.add(attr.name);
            }
            
            sql.append(",\n");
        }
        
        if (!primaryKeys.isEmpty()) {
            sql.append("    PRIMARY KEY (");
            for (int i = 0; i < primaryKeys.size(); i++) {
                sql.append(primaryKeys.get(i));
                if (i < primaryKeys.size() - 1) {
                    sql.append(", ");
                }
            }
            sql.append(")\n");
        } else {
            sql.delete(sql.length() - 2, sql.length());
            sql.append("\n");
        }
        
        sql.append(");");
        
        return sql.toString();
    }
    
    private static String generateForeignKeyStatement(Relationship relationship) {
        StringBuilder sql = new StringBuilder();
        
        if (relationship.type.equals("many-to-many")) {
            String junctionTable;
            if (relationship.name != null && !relationship.name.isEmpty()) {
                junctionTable = relationship.name.toLowerCase().replaceAll("\\s+", "_");
            } else {
                junctionTable = relationship.sourceClass + "_" + relationship.targetClass;
            }
            
            sql.append("CREATE TABLE ").append(junctionTable).append(" (\n");
            sql.append("    ").append(relationship.sourceClass.toLowerCase()).append("_id INT,\n");
            sql.append("    ").append(relationship.targetClass.toLowerCase()).append("_id INT,\n");
            sql.append("    PRIMARY KEY (").append(relationship.sourceClass.toLowerCase()).append("_id, ")
               .append(relationship.targetClass.toLowerCase()).append("_id),\n");
            sql.append("    FOREIGN KEY (").append(relationship.sourceClass.toLowerCase()).append("_id) ")
               .append("REFERENCES ").append(relationship.sourceClass).append("(id),\n");
            sql.append("    FOREIGN KEY (").append(relationship.targetClass.toLowerCase()).append("_id) ")
               .append("REFERENCES ").append(relationship.targetClass).append("(id)\n");
            sql.append(");");
        } else if (relationship.type.equals("one-to-many")) {
            String fkColumnName = relationship.getForeignKeyColumnName();
            
            sql.append("ALTER TABLE ").append(relationship.targetClass);
            sql.append(" ADD COLUMN ").append(fkColumnName).append(" INT,");
            sql.append("\n ADD CONSTRAINT FK_").append(relationship.targetClass).append("_")
               .append(relationship.sourceClass).append(" FOREIGN KEY (")
               .append(fkColumnName).append(") ")
               .append("REFERENCES ").append(relationship.sourceClass).append("(id);");
        } else if (relationship.type.equals("one-to-one")) {
            String fkColumnName = relationship.getForeignKeyColumnName();
            
            sql.append("ALTER TABLE ").append(relationship.targetClass);
            sql.append(" ADD COLUMN ").append(fkColumnName).append(" INT UNIQUE,");
            sql.append("\n ADD CONSTRAINT FK_").append(relationship.targetClass).append("_")
               .append(relationship.sourceClass).append(" FOREIGN KEY (")
               .append(fkColumnName).append(") ")
               .append("REFERENCES ").append(relationship.sourceClass).append("(id);");
        }
        
        return sql.toString();
    }
    
    private static String mapUMLTypeToSQL(String umlType) {
        if (umlType == null || umlType.isEmpty()) {
            return "VARCHAR(255)";
        }
        
        umlType = umlType.replaceAll("\\s*\\bFK\\b\\s*", "").trim();
        umlType = umlType.toLowerCase();
        
        Pattern sizePattern = Pattern.compile("(\\w+)\\s*\\((\\d+)\\)");
        Matcher sizeMatcher = sizePattern.matcher(umlType);
        
        if (sizeMatcher.find()) {
            String baseType = sizeMatcher.group(1).toLowerCase();
            String size = sizeMatcher.group(2);
            
            if (baseType.contains("string") || baseType.contains("varchar")) {
                return "VARCHAR(" + size + ")";
            } else if (baseType.contains("char")) {
                return "CHAR(" + size + ")";
            } else if (baseType.contains("decimal") || baseType.contains("numeric")) {
                if (umlType.contains(",")) {
                    return "DECIMAL" + umlType.substring(umlType.indexOf('('));
                } else {
                    return "DECIMAL(" + size + ",0)";
                }
            }
        }
        
        if (umlType.contains("string") || umlType.contains("text")) {
            if (umlType.contains("long") || umlType.contains("big")) {
                return "TEXT";
            } else {
                return "VARCHAR(255)";
            }
        } else if (umlType.contains("int") || umlType.contains("integer")) {
            if (umlType.contains("big") || umlType.contains("long")) {
                return "BIGINT";
            } else if (umlType.contains("small") || umlType.contains("tiny")) {
                return "SMALLINT";
            } else {
                return "INT";
            }
        } else if (umlType.contains("float")) {
            return "FLOAT";
        } else if (umlType.contains("double") || umlType.contains("real")) {
            return "DOUBLE";
        } else if (umlType.contains("decimal") || umlType.contains("numeric")) {
            return "DECIMAL(10,2)";
        } else if (umlType.contains("bool") || umlType.contains("boolean")) {
            return "BOOLEAN";
        } else if (umlType.contains("date")) {
            if (umlType.contains("time")) {
                return "DATETIME";
            } else {
                return "DATE";
            }
        } else if (umlType.contains("time")) {
            if (umlType.contains("stamp")) {
                return "TIMESTAMP";
            } else {
                return "TIME";
            }
        } else if (umlType.contains("blob") || umlType.contains("binary")) {
            if (umlType.contains("long") || umlType.contains("big")) {
                return "LONGBLOB";
            } else {
                return "BLOB";
            }
        } else {
            return "VARCHAR(255)";
        }
    }
    
    private static class Attribute {
        String name;
        String type;
        boolean primaryKey;
        boolean autoIncrement;
        
        public Attribute(String name, String type, boolean primaryKey, boolean autoIncrement) {
            this.name = name;
            this.type = type;
            this.primaryKey = primaryKey;
            this.autoIncrement = autoIncrement;
        }
    }
    
    private static class Relationship {
        String sourceClass;
        String targetClass;
        String type;
        String name;
        
        public Relationship(String sourceClass, String targetClass, String type, String name) {
            this.sourceClass = sourceClass;
            this.targetClass = targetClass;
            this.type = type;
            this.name = name;
        }
        
        public String getForeignKeyColumnName() {
            if (name != null && !name.isEmpty()) {
                return name.toLowerCase().replaceAll("\\s+", "_") + "_" + sourceClass.toLowerCase() + "_id";
            } else {
                return sourceClass.toLowerCase() + "_id";
            }
        }
    }
}