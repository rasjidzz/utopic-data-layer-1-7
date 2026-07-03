package com.risjad.springdemo.dto;

import java.math.BigDecimal;
import java.util.List;

public class CreditApplicationDashboardResponse {
    private Long branchId;

    private Long totalApplications;

    private BigDecimal totalLoanAmount;

    private BigDecimal averageLoanAmount;

    private BigDecimal minimumLoanAmount;

    private BigDecimal maximumLoanAmount;

    private List<DashboardGroupResponse> applicationsByStatus;

    private List<DashboardGroupResponse> applicationsByTenorMonth;

    private List<DashboardGroupResponse> applicationsByVehicleBrand;

    public CreditApplicationDashboardResponse(Long branchId, Long totalApplications, BigDecimal totalLoanAmount, BigDecimal averageLoanAmount, BigDecimal minimumLoanAmount, BigDecimal maximumLoanAmount, List<DashboardGroupResponse> applicationsByStatus, List<DashboardGroupResponse> applicationsByTenorMonth, List<DashboardGroupResponse> applicationsByVehicleBrand) {
        this.branchId = branchId;
        this.totalApplications = totalApplications;
        this.totalLoanAmount = totalLoanAmount;
        this.averageLoanAmount = averageLoanAmount;
        this.minimumLoanAmount = minimumLoanAmount;
        this.maximumLoanAmount = maximumLoanAmount;
        this.applicationsByStatus = applicationsByStatus;
        this.applicationsByTenorMonth = applicationsByTenorMonth;
        this.applicationsByVehicleBrand = applicationsByVehicleBrand;
    }

    public Long getBranchId() {
        return branchId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }

    public Long getTotalApplications() {
        return totalApplications;
    }

    public void setTotalApplications(Long totalApplications) {
        this.totalApplications = totalApplications;
    }

    public BigDecimal getTotalLoanAmount() {
        return totalLoanAmount;
    }

    public void setTotalLoanAmount(BigDecimal totalLoanAmount) {
        this.totalLoanAmount = totalLoanAmount;
    }

    public BigDecimal getAverageLoanAmount() {
        return averageLoanAmount;
    }

    public void setAverageLoanAmount(BigDecimal averageLoanAmount) {
        this.averageLoanAmount = averageLoanAmount;
    }

    public BigDecimal getMinimumLoanAmount() {
        return minimumLoanAmount;
    }

    public void setMinimumLoanAmount(BigDecimal minimumLoanAmount) {
        this.minimumLoanAmount = minimumLoanAmount;
    }

    public BigDecimal getMaximumLoanAmount() {
        return maximumLoanAmount;
    }

    public void setMaximumLoanAmount(BigDecimal maximumLoanAmount) {
        this.maximumLoanAmount = maximumLoanAmount;
    }

    public List<DashboardGroupResponse> getApplicationsByStatus() {
        return applicationsByStatus;
    }

    public void setApplicationsByStatus(List<DashboardGroupResponse> applicationsByStatus) {
        this.applicationsByStatus = applicationsByStatus;
    }

    public List<DashboardGroupResponse> getApplicationsByTenorMonth() {
        return applicationsByTenorMonth;
    }

    public void setApplicationsByTenorMonth(List<DashboardGroupResponse> applicationsByTenorMonth) {
        this.applicationsByTenorMonth = applicationsByTenorMonth;
    }

    public List<DashboardGroupResponse> getApplicationsByVehicleBrand() {
        return applicationsByVehicleBrand;
    }

    public void setApplicationsByVehicleBrand(List<DashboardGroupResponse> applicationsByVehicleBrand) {
        this.applicationsByVehicleBrand = applicationsByVehicleBrand;
    }
}
