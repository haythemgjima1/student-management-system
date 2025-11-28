package com.dbmanager.model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.dbmanager.util.SQLParser;

public class SQLScriptExecutor {
    private DatabaseConnection dbConnection;
    
    public SQLScriptExecutor() {
        dbConnection = DatabaseConnection.getInstance();
    }
    
    public String parseScript(String filePath) throws IOException {
        StringBuilder script = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                script.append(line).append("\n");
            }
        }
        return script.toString();
    }
    
    public List<String> executeScript(String script) throws SQLException {
        List<String> results = new ArrayList<>();
        List<String> statements = SQLParser.parseStatements(script);
        
        for (String statement : statements) {
            try {
                int rowsAffected = dbConnection.executeUpdate(statement);
                results.add("Execution successful: " + rowsAffected + " row(s) affected");
            } catch (SQLException e) {
                results.add("Error: " + e.getMessage());
                throw e;
            }
        }
        
        return results;
    }
    
    public boolean validateScript(String script) {
        List<String> statements = SQLParser.parseStatements(script);
        for (String statement : statements) {
            if (!SQLParser.validateSyntax(statement)) {
                return false;
            }
        }
        return true;
    }
} 