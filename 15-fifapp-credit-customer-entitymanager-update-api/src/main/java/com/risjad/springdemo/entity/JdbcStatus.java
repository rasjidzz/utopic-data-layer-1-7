package com.risjad.springdemo.entity;

public class JdbcStatus {
    private boolean connected;
    private String databaseName;
    private String message;

    public boolean isConnected() {
        return connected;
    }

    public void setConnected(boolean connected) {
        this.connected = connected;
    }

    public String getDatabaseName() {
        return databaseName;
    }

    public void setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public JdbcStatus(boolean connected, String databaseName, String message) {
        this.connected = connected;
        this.databaseName = databaseName;
        this.message = message;
    }

}
