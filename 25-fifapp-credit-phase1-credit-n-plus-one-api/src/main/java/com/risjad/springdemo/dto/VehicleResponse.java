package com.risjad.springdemo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VehicleResponse {
    private Long id;
    private String plateNumber;
    private String brand;
    private String model;
    private int manufacturingYear;
    private Timestamp createdAt;
}
