package com.risjad.springdemo.service.impl;

import com.risjad.springdemo.common.NotFoundException;
import com.risjad.springdemo.dto.*;
import com.risjad.springdemo.entity.CreditApplication;
import com.risjad.springdemo.entity.Customer;
import com.risjad.springdemo.entity.Vehicle;
import com.risjad.springdemo.repository.CreditApplicationRepository;
import com.risjad.springdemo.repository.CustomerRepository;
import com.risjad.springdemo.repository.VehicleRepository;
import com.risjad.springdemo.service.CreditApplicationService;
import com.risjad.springdemo.service.DashboardCacheService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Duration;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CreditApplicationServiceImpl implements CreditApplicationService {
    private static final String SUBMITTED_STATUS = "SUBMITTED";
    private final CreditApplicationRepository creditApplicationRepository;
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private static final Long DEFAULT_BRANCH_ID = 10L;
    private final DashboardCacheService dashboardCacheService;
    private static final Logger log = LoggerFactory.getLogger(CreditApplicationServiceImpl.class);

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
                creditApplication.getStatus(),
                creditApplication.getBranchId()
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
        dashboardCacheService.evict(savedCreditApplication.getBranchId(), "credit-application-created");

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

    @Override
    public CreditApplicationDashboardResponse getDashboard(Long branchId) {
//        Object[] summary = unwrapSingleRow(creditApplicationRepository.calculateDashboardSummary(branchId));
//
//        return new CreditApplicationDashboardResponse(
//                branchId,
//                toLong(summary[0]),
//                toBigDecimal(summary[1]),
//                toBigDecimal(summary[2]),
//                toBigDecimal(summary[3]),
//                toBigDecimal(summary[4]),
//                toDashboardGroups(creditApplicationRepository.calculateDashboardByStatus(branchId)),
//                toDashboardGroups(creditApplicationRepository.calculateDashboardByTenorMonth(branchId)),
//                toDashboardGroups(creditApplicationRepository.calculateDashboardByVehicleBrand(branchId))
//        );
        long startTime = System.nanoTime();

        CreditApplicationDashboardResponse cachedDashboard = dashboardCacheService.get(branchId);

        if (cachedDashboard != null) {
            log.info("[DASHBOARD SERVICE] branchId={} source=redis elapsedMs={}",
                    branchId,
                    elapsedMs(startTime));
            return cachedDashboard;
        }

        CreditApplicationDashboardResponse dashboard = loadDashboardFromDatabase(branchId);
        dashboardCacheService.put(branchId, dashboard);
        log.info("[DASHBOARD SERVICE] branchId={} source=database elapsedMs={}",
                branchId,
                elapsedMs(startTime));

        return dashboard;
    }
    private CreditApplicationDashboardResponse loadDashboardFromDatabase(Long branchId) {
        long startTime = System.nanoTime();
        Object[] summary = unwrapSingleRow(creditApplicationRepository.calculateDashboardSummary(branchId));

        CreditApplicationDashboardResponse dashboard = new CreditApplicationDashboardResponse(
                branchId,
                toLong(summary[0]),
                toBigDecimal(summary[1]),
                toBigDecimal(summary[2]),
                toBigDecimal(summary[3]),
                toBigDecimal(summary[4]),
                toDashboardGroups(creditApplicationRepository.calculateDashboardByStatus(branchId)),
                toDashboardGroups(creditApplicationRepository.calculateDashboardByTenorMonth(branchId)),
                toDashboardGroups(creditApplicationRepository.calculateDashboardByVehicleBrand(branchId))
        );

        log.info("[DATABASE QUERY] dashboard aggregation branchId={} queryCount=4 elapsedMs={}",
                branchId,
                elapsedMs(startTime));
        return dashboard;
    }

    private List<DashboardGroupResponse> toDashboardGroups(List<Object[]> rows) {
        return rows.stream()
                .map(row -> new DashboardGroupResponse(
                        String.valueOf(row[0]),
                        toLong(row[1]),
                        toBigDecimal(row[2])
                ))
                .toList();
    }

    private Long getBranchIdOrDefault(Long branchId) {
        if (branchId == null) {
            return DEFAULT_BRANCH_ID;
        }

        return branchId;
    }

    private Object[] unwrapSingleRow(Object result) {
        if (result instanceof Object[] row && row.length == 1 && row[0] instanceof Object[] nestedRow) {
            return nestedRow;
        }

        return (Object[]) result;
    }

    private Long toLong(Object value) {
        if (value instanceof BigInteger bigInteger) {
            return bigInteger.longValue();
        }

        if (value instanceof Number number) {
            return number.longValue();
        }

        return Long.valueOf(String.valueOf(value));
    }

    private BigDecimal toBigDecimal(Object value) {
        if (value instanceof BigDecimal bigDecimal) {
            return bigDecimal;
        }

        if (value instanceof BigInteger bigInteger) {
            return new BigDecimal(bigInteger);
        }

        if (value instanceof Number number) {
            return BigDecimal.valueOf(number.doubleValue());
        }

        return new BigDecimal(String.valueOf(value));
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
        response.setBranchId(creditApplication.getBranchId());

        return response;
    }
    private long elapsedMs(long startTime) {
        return Duration.ofNanos(System.nanoTime() - startTime).toMillis();
    }

}
