package com.risjad.springdemo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "vehicles")
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "plate_number")
    private String plate_number;
    @Column(name = "brand")
    private String brand;
    @Column(name = "model")
    private String model;
    @Column(name = "manufacturing_year")
    private int manufacturingYear;

    public Vehicle(String plate_number, String brand, String model, int manufacturingYear) {
        this.plate_number = plate_number;
        this.brand = brand;
        this.model = model;
        this.manufacturingYear = manufacturingYear;
    }
}
