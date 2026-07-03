package com.risjad.springdemo.dto;

import java.math.BigDecimal;

public class DashboardGroupResponse {
    private String label;

    private Long applicationCount;

    private BigDecimal totalLoanAmount;

    public DashboardGroupResponse(String label, Long applicationCount, BigDecimal totalLoanAmount) {
        this.label = label;
        this.applicationCount = applicationCount;
        this.totalLoanAmount = totalLoanAmount;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Long getApplicationCount() {
        return applicationCount;
    }

    public void setApplicationCount(Long applicationCount) {
        this.applicationCount = applicationCount;
    }

    public BigDecimal getTotalLoanAmount() {
        return totalLoanAmount;
    }

    public void setTotalLoanAmount(BigDecimal totalLoanAmount) {
        this.totalLoanAmount = totalLoanAmount;
    }
}
