package com.dbmanager.util;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SQLParser {
    
    public static List<String> parseStatements(String script) {
        List<String> statements = new ArrayList<>();
        script = removeComments(script);
        Pattern pattern = Pattern.compile("(.*?);", Pattern.DOTALL);
        Matcher matcher = pattern.matcher(script);
        while (matcher.find()) {
            String statement = matcher.group(1).trim();
            if (!statement.isEmpty()) {
                statements.add(statement);
            }
        }
        return statements;
    }
    
    public static boolean validateSyntax(String statement) {
        statement = statement.trim().toUpperCase();
        if (statement.isEmpty()) {
            return false;
        }
        String[] validKeywords = {
            "CREATE TABLE", "ALTER TABLE", "DROP TABLE",
            "INSERT INTO", "UPDATE", "DELETE FROM",
            "SELECT", "CREATE DATABASE", "DROP DATABASE",
            "CREATE INDEX", "DROP INDEX", "CREATE VIEW",
            "DROP VIEW", "CREATE TRIGGER", "DROP TRIGGER"
        };
        boolean hasValidKeyword = false;
        for (String keyword : validKeywords) {
            if (statement.startsWith(keyword)) {
                hasValidKeyword = true;
                break;
            }
        }
        if (!hasValidKeyword) {
            return false;
        }
        int openParenCount = 0;
        int closeParenCount = 0;
        boolean inString = false;
        boolean escaped = false;
        for (char c : statement.toCharArray()) {
            if (c == '\'' && !escaped) {
                inString = !inString;
            }
            if (!inString) {
                if (c == '(') openParenCount++;
                if (c == ')') closeParenCount++;
            }
            escaped = (c == '\\' && !escaped);
        }
        if (openParenCount != closeParenCount) {
            return false;
        }
        int singleQuoteCount = 0;
        int doubleQuoteCount = 0;
        escaped = false;
        for (char c : statement.toCharArray()) {
            if (c == '\'' && !escaped) singleQuoteCount++;
            if (c == '"' && !escaped) doubleQuoteCount++;
            escaped = (c == '\\' && !escaped);
        }
        if (singleQuoteCount % 2 != 0 || doubleQuoteCount % 2 != 0) {
            return false;
        }
        return true;
    }
    
    public static String formatSQL(String sql) {
        sql = sql.trim();
        String[] keywords = {
            "SELECT", "FROM", "WHERE", "AND", "OR", "INSERT", "UPDATE", 
            "DELETE", "CREATE", "DROP", "ALTER", "TABLE", "INTO", "VALUES",
            "GROUP BY", "ORDER BY", "HAVING", "JOIN", "LEFT", "RIGHT", "INNER",
            "OUTER", "ON", "AS", "DISTINCT", "UNION", "ALL", "EXISTS", "IN",
            "BETWEEN", "LIKE", "IS", "NULL", "NOT", "ASC", "DESC"
        };
        for (String keyword : keywords) {
            String pattern = "(?i)\\b" + keyword + "\\b";
            sql = sql.replaceAll(pattern, keyword);
        }
        for (String keyword : new String[]{
            "SELECT", "FROM", "WHERE", "INSERT", "UPDATE", "DELETE", 
            "CREATE", "DROP", "ALTER", "GROUP BY", "ORDER BY", "HAVING",
            "JOIN", "UNION"
        }) {
            sql = sql.replaceAll("(?i)\\b" + keyword + "\\b", "\n" + keyword);
        }
        String[] lines = sql.split("\n");
        StringBuilder formatted = new StringBuilder();
        int indent = 0;
        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty()) continue;
            if (line.startsWith(")") || line.startsWith("END")) {
                indent--;
            }
            for (int i = 0; i < indent; i++) {
                formatted.append("    ");
            }
            formatted.append(line).append("\n");
            if (line.endsWith("(") || line.startsWith("BEGIN")) {
                indent++;
            }
        }
        return formatted.toString();
    }
    
    private static String removeComments(String script) {
        script = script.replaceAll("--.*?\\n", " ");
        script = script.replaceAll("/\\*.*?\\*/", " ");
        return script;
    }
}