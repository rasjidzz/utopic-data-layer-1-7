package com.risjad.springdemo.controller;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.RestController;

import com.risjad.springdemo.entity.DatabaseSchemaStatus;
import com.risjad.springdemo.entity.JdbcStatus;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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

    @GetMapping("/schema")
    public DatabaseSchemaStatus getDatabaseSchema() {
        List<String> tables = jdbcTemplate.queryForList(
                """
                        select table_name
                        from information_schema.tables
                        where table_name = 'flyway_training'
                        order by table_name
                        """, String.class);

        return new DatabaseSchemaStatus("flyway_training", tables, "Flyway migration has prepared the database schema");
    }

}
