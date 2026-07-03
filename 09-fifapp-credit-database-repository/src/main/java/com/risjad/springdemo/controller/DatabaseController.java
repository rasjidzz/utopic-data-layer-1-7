package com.risjad.springdemo.controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RestController;

import com.risjad.springdemo.entity.JdbcStatus;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/database")
public class DatabaseController {
    private final JdbcTemplate jdbcTemplate;

    @GetMapping("/ping")
    public JdbcStatus pingDatabase() {
        String databaseName = jdbcTemplate.queryForObject("Select current_database()", String.class);
        return new JdbcStatus(
                true, databaseName, "Postgres connection is ok");
    }

}
