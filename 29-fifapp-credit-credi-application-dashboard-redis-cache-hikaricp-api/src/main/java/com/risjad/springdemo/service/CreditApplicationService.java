package com.risjad.springdemo.service;

import com.risjad.springdemo.dto.CreateCreditApplicationRequest;
import com.risjad.springdemo.dto.CreditApplicationDashboardResponse;
import com.risjad.springdemo.dto.CreditApplicationResponse;
import com.risjad.springdemo.dto.CreditApplicationSummaryResponse;

import java.util.List;

public interface CreditApplicationService {
    CreditApplicationResponse createCreditApplication(CreateCreditApplicationRequest request);
    CreditApplicationResponse getCreditApplicationById(Long id);
    List<CreditApplicationResponse> getAllCreditApplications();
    List<CreditApplicationResponse> getCreditApplications(String status);
    CreditApplicationSummaryResponse getCreditApplicationSummary(Long id);
    CreditApplicationDashboardResponse getDashboard(Long branchId);
}
