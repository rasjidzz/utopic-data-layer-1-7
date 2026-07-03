package com.risjad.springdemo.dto;

import java.math.BigDecimal;

public class CreditApplicationSummaryResponse {

    private Long id;

    private String status;

    private String customerName;

    private String customerPhoneNumber;

    private String vehicleName;

    private String plateNumber;

    private BigDecimal loanAmount;

    private Integer tenorMonth;

    public CreditApplicationSummaryResponse(Long id, String status, String customerName, String customerPhoneNumber,
                                            String vehicleName, String plateNumber, BigDecimal loanAmount,
                                            Integer tenorMonth) {
        this.id = id;
        this.status = status;
        this.customerName = customerName;
        this.customerPhoneNumber = customerPhoneNumber;
        this.vehicleName = vehicleName;
        this.plateNumber = plateNumber;
        this.loanAmount = loanAmount;
        this.tenorMonth = tenorMonth;
    }

    public Long getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerPhoneNumber() {
        return customerPhoneNumber;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }

    public Integer getTenorMonth() {
        return tenorMonth;
    }
}
