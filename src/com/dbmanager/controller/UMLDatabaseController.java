package com.dbmanager.controller;

import java.sql.SQLException;
import java.util.List;

import com.dbmanager.model.SQLScriptExecutor;
import com.dbmanager.util.UMLDatabaseGenerator;

public class UMLDatabaseController {
    private SQLScriptExecutor scriptExecutor;
    public UMLDatabaseController() {
        scriptExecutor = new SQLScriptExecutor();
    }
    public String generateSQLFromUML(String umlCode) {
        return UMLDatabaseGenerator.generateSQLFromUML(umlCode);
    }
    public List<String> createDatabaseFromUML(String umlCode) throws SQLException {
        String sqlScript = generateSQLFromUML(umlCode);
        return scriptExecutor.executeScript(sqlScript);
    }
    public boolean validateUMLScript(String umlCode) {
        String sqlScript = generateSQLFromUML(umlCode);
        return scriptExecutor.validateScript(sqlScript);
    }
}