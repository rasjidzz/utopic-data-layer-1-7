package com.risjad.springdemo.database;

import com.risjad.springdemo.dto.DatabasePoolStatus;

public record DatabaseConnectionHoldResponse (
        String message,
        long durationMs,
        String connectionDescription,
        DatabasePoolStatus poolStatusWhileHeld
){}