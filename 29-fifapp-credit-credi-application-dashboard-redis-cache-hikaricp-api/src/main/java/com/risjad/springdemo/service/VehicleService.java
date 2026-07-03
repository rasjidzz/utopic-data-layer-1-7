package com.risjad.springdemo.service;

import com.risjad.springdemo.dto.CreateVehicleRequest;
import com.risjad.springdemo.dto.VehicleResponse;
import com.risjad.springdemo.entity.Vehicle;

import java.util.List;

public interface VehicleService {
    Vehicle getVehicleById(Long id);
    List<Vehicle> getAll();
    VehicleResponse createVehicle(CreateVehicleRequest request);
}
