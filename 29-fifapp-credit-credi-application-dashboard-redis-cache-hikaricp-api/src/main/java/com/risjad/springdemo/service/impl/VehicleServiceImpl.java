package com.risjad.springdemo.service.impl;

import com.risjad.springdemo.dto.CreateVehicleRequest;
import com.risjad.springdemo.dto.VehicleResponse;
import com.risjad.springdemo.entity.Vehicle;
import com.risjad.springdemo.repository.VehicleRepository;
import com.risjad.springdemo.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {
    public final VehicleRepository vehicleRepository;

    @Override
    public Vehicle getVehicleById(Long id) {
        Optional<Vehicle> vehicle = vehicleRepository.findById(id);
        if (vehicle.isPresent()){
            return vehicle.get();
        }
        return null;
    }

    @Override
    public List<Vehicle> getAll() {
        List<Vehicle> vehicles = vehicleRepository.findAll();
        return vehicles;
    }

    @Override
    @Transactional
    public VehicleResponse createVehicle(CreateVehicleRequest request) {
        Vehicle newVehicle = new Vehicle(
                request.getPlateNumber(),
                request.getBrand(),
                request.getModel(),
                request.getManufacturingYear()
        );
        return toResponse(vehicleRepository.save(newVehicle));
    }
    public VehicleResponse toResponse(Vehicle vehicle){
        VehicleResponse response = new VehicleResponse();
        response.setId(vehicle.getId());
        response.setBrand(vehicle.getBrand());
        response.setModel(vehicle.getModel());
        response.setManufacturingYear(vehicle.getManufacturingYear());
        response.setPlateNumber(vehicle.getPlate_number());
        return response;
    }
}
