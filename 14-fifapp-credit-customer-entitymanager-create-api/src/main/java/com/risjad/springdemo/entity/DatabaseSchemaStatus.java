package com.risjad.springdemo.entity;

import java.util.List;

public class DatabaseSchemaStatus {
    private String schemaName;
    private List<String> tables;
    private String message;

    public String getSchemaName() {
        return schemaName;
    }

    public void setSchemaName(String schemaName) {
        this.schemaName = schemaName;
    }

    public List<String> getTables() {
        return tables;
    }

    public void setTables(List<String> tables) {
        this.tables = tables;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public DatabaseSchemaStatus(String schemaName, List<String> tables, String message) {
        this.schemaName = schemaName;
        this.tables = tables;
        this.message = message;
    }

}
