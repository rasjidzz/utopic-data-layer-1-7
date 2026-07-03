package com.risjad.springdemo.rest;

import com.risjad.springdemo.common.ApiResponse;
import com.risjad.springdemo.common.NotFoundException;
import com.risjad.springdemo.dto.CreateVehicleRequest;
import com.risjad.springdemo.dto.CustomerResponse;
import com.risjad.springdemo.dto.VehicleResponse;
import com.risjad.springdemo.entity.Customer;
import com.risjad.springdemo.entity.Vehicle;
import com.risjad.springdemo.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vehicles")
@RequiredArgsConstructor
public class VehicleController {
    private final VehicleService vehicleService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Vehicle>>> getAll(){
        ApiResponse<List<Vehicle>> response = new ApiResponse<>(
                200,
                "Successfully get All Data",
                vehicleService.getAll()
        );
    return ResponseEntity.ok(response);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Vehicle>> getById(@PathVariable Long id){
        Vehicle vehicle = vehicleService.getVehicleById(id);
        if(vehicle == null){
            throw new NotFoundException("Vehicle not found with id : "+ id);
        }
        ApiResponse<Vehicle> response = new ApiResponse<>(
                200,
                "Success get Vehicle",
                vehicle);

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<VehicleResponse>> createVehicle(@RequestBody CreateVehicleRequest request){
        VehicleResponse saved = vehicleService.createVehicle(request);
        ApiResponse<VehicleResponse> response = new ApiResponse<>(
                201,
                "Vehicle created successfully",
                saved);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
