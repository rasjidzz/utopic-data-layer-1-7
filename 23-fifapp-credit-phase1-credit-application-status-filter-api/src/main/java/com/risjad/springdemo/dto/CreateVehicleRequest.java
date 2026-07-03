package com.risjad.springdemo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CreateVehicleRequest {
    @JsonProperty("plate_number")
    private String plateNumber;

    @JsonProperty("brand")
    private String brand;

    @JsonProperty("model")
    private String model;

    @JsonProperty("manufacturing_year")
    private int manufacturingYear;

}
