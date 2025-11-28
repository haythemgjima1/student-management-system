package com.dbmanager.util;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class MetadataUtil {
    
    public static Map<String, Object> extractColumnMetadata(ResultSet rs) throws SQLException {
        Map<String, Object> column = new HashMap<>();
        column.put("COLUMN_NAME", rs.getString("COLUMN_NAME"));
        column.put("TYPE_NAME", rs.getString("TYPE_NAME"));
        column.put("COLUMN_SIZE", rs.getInt("COLUMN_SIZE"));
        column.put("NULLABLE", rs.getInt("NULLABLE"));
        column.put("COLUMN_DEF", rs.getString("COLUMN_DEF"));
        column.put("REMARKS", rs.getString("REMARKS"));
        return column;
    }
    
    public static Map<String, Object> extractRelationshipMetadata(ResultSet rs) throws SQLException {
        Map<String, Object> relationship = new HashMap<>();
        relationship.put("PKTABLE_NAME", rs.getString("PKTABLE_NAME"));
        relationship.put("PKCOLUMN_NAME", rs.getString("PKCOLUMN_NAME"));
        relationship.put("FKTABLE_NAME", rs.getString("FKTABLE_NAME"));
        relationship.put("FKCOLUMN_NAME", rs.getString("FKCOLUMN_NAME"));
        relationship.put("FK_NAME", rs.getString("FK_NAME"));
        relationship.put("PK_NAME", rs.getString("PK_NAME"));
        return relationship;
    }
    
    public static Map<String, Object> extractTableMetadata(ResultSet rs) throws SQLException {
        Map<String, Object> table = new HashMap<>();
        table.put("TABLE_NAME", rs.getString("TABLE_NAME"));
        table.put("TABLE_TYPE", rs.getString("TABLE_TYPE"));
        table.put("REMARKS", rs.getString("REMARKS"));
        return table;
    }
} 