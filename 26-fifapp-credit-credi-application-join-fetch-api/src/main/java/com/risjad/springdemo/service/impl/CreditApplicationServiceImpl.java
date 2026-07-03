package com.risjad.springdemo.service.impl;

import com.risjad.springdemo.common.NotFoundException;
import com.risjad.springdemo.dto.CreateCreditApplicationRequest;
import com.risjad.springdemo.dto.CreditApplicationResponse;
import com.risjad.springdemo.dto.CreditApplicationSummaryResponse;
import com.risjad.springdemo.entity.CreditApplication;
import com.risjad.springdemo.entity.Customer;
import com.risjad.springdemo.entity.Vehicle;
import com.risjad.springdemo.repository.CreditApplicationRepository;
import com.risjad.springdemo.repository.CustomerRepository;
import com.risjad.springdemo.repository.VehicleRepository;
import com.risjad.springdemo.service.CreditApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CreditApplicationServiceImpl implements CreditApplicationService {
    private static final String SUBMITTED_STATUS = "SUBMITTED";
    private final CreditApplicationRepository creditApplicationRepository;
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;

    private CreditApplicationResponse toResponse(CreditApplication creditApplication) {
        Customer customer = creditApplication.getCustomer();
        Vehicle vehicle = creditApplication.getVehicle();

        return new CreditApplicationResponse(
                creditApplication.getId(),
                customer.getId(),
                customer.getFullName(),
                vehicle.getId(),
                vehicle.getPlate_number(),
                creditApplication.getLoanAmount(),
                creditApplication.getTenorMonth(),
                creditApplication.getStatus()
        );
    }

    @Override
    @Transactional
    public CreditApplicationResponse createCreditApplication(CreateCreditApplicationRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new NotFoundException("Customer not found with id : "+ request.getCustomerId()));
        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new NotFoundException("Vehicle not found with id : " + request.getVehicleId()));

        CreditApplication creditApplication = new CreditApplication(
                customer,
                vehicle,
                request.getLoanAmount(),
                request.getTenorMonth(),
                SUBMITTED_STATUS
        );

        CreditApplication savedCreditApplication = creditApplicationRepository.save(creditApplication);

        return toResponse(savedCreditApplication);
    }

    @Override
    public CreditApplicationResponse getCreditApplicationById(Long id) {
        return creditApplicationRepository.findById(id)
                .map(this::toResponse)
                .orElse(null);
    }

    @Override
    public List<CreditApplicationResponse> getAllCreditApplications() {
//        return creditApplicationRepository.findAll()
        return creditApplicationRepository.findAllWithCustomerAndVehicle()
                .stream()
                .map(this::mapToResponse)
                .toList();

    }

    @Override
    public List<CreditApplicationResponse> getCreditApplications(String status) {
//        return creditApplicationRepository.findByStatus(status)
        return creditApplicationRepository.findByStatusWithCustomerAndVehicle(status)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public CreditApplicationSummaryResponse getCreditApplicationSummary(Long id) {
        return creditApplicationRepository.findById(id)
                .map(this::toSummaryResponse)
                .orElse(null);
    }
    private CreditApplicationSummaryResponse toSummaryResponse(CreditApplication creditApplication) {
        Customer customer = creditApplication.getCustomer();
        Vehicle vehicle = creditApplication.getVehicle();
        String vehicleName = vehicle.getBrand() + " " + vehicle.getModel();

        return new CreditApplicationSummaryResponse(
                creditApplication.getId(),
                creditApplication.getStatus(),
                customer.getFullName(),
                customer.getPhoneNumber(),
                vehicleName,
                vehicle.getPlate_number(),
                creditApplication.getLoanAmount(),
                creditApplication.getTenorMonth()
        );
    }

    private CreditApplicationResponse mapToResponse(
            CreditApplication creditApplication) {
        Customer customer = creditApplication.getCustomer();
        Vehicle vehicle = creditApplication.getVehicle();

        CreditApplicationResponse response =
                new CreditApplicationResponse();

        response.setId(creditApplication.getId());

        response.setCustomerId(
                creditApplication.getCustomer().getId());

        response.setVehicleId(
                creditApplication.getVehicle().getId());

        response.setLoanAmount(
                creditApplication.getLoanAmount());

        response.setTenorMonth(
                creditApplication.getTenorMonth());

        response.setStatus(
                creditApplication.getStatus());

        response.setCustomerName(customer.getFullName());
        response.setPlateNumber(vehicle.getPlate_number());

        return response;
    }

}
