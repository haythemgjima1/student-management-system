package com.dbmanager.controller;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.dbmanager.model.SQLScriptExecutor;
import com.dbmanager.util.FileUtil;

public class SQLScriptController {
    private SQLScriptExecutor executor;
    
    public SQLScriptController() {
        executor = new SQLScriptExecutor();
    }
    
    public String executeScript(String script) {
        try {
            List<String> results = executor.executeScript(script);
            return String.join("\n", results);
        } catch (SQLException e) {
            return "Execution error: " + e.getMessage();
        }
    }
    
    public String loadScriptFromFile(File file) {
        try {
            return executor.parseScript(file.getAbsolutePath());
        } catch (IOException e) {
            return "-- Error loading file: " + e.getMessage();
        }
    }
    
    public boolean saveScriptToFile(String script, File file) {
        try {
            FileUtil.writeFile(script, file.getAbsolutePath());
            return true;
        } catch (IOException e) {
            System.err.println("Error saving file: " + e.getMessage());
            return false;
        }
    }
    
    public boolean validateScript(String script) {
        return executor.validateScript(script);
    }
} 