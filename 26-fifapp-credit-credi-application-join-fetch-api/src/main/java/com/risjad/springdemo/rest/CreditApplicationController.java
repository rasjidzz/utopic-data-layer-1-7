package com.risjad.springdemo.rest;

import com.risjad.springdemo.common.ApiResponse;
import com.risjad.springdemo.common.NotFoundException;
import com.risjad.springdemo.dto.CreateCreditApplicationRequest;
import com.risjad.springdemo.dto.CreditApplicationResponse;
import com.risjad.springdemo.dto.CreditApplicationSummaryResponse;
import com.risjad.springdemo.entity.Customer;
import com.risjad.springdemo.service.CreditApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/credit-applications")
@RequiredArgsConstructor
public class CreditApplicationController {
    private final CreditApplicationService creditApplicationService;

    @GetMapping("/{creditApplicationId}")
    public ResponseEntity<ApiResponse<CreditApplicationResponse>> getCreditApplication(@PathVariable Long creditApplicationId) {
        CreditApplicationResponse creditApplication = creditApplicationService.getCreditApplicationById(
                creditApplicationId
        );

        if (creditApplication == null) {
            throw new NotFoundException( "Credit Appliction not found with id : " + creditApplicationId);
        }
        ApiResponse<CreditApplicationResponse> response = new ApiResponse<>(
                200,
                "Success get customer",
                creditApplication);

        return ResponseEntity.ok(response);
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public CreditApplicationResponse addCreditApplication(@RequestBody CreateCreditApplicationRequest request) {
        return creditApplicationService.createCreditApplication(request);
    }


//    @GetMapping
//    public ResponseEntity<ApiResponse<List<CreditApplicationResponse>>> getAll() {
//
//        List<CreditApplicationResponse> data =
//                creditApplicationService.getAllCreditApplications();
//
//        ApiResponse<List<CreditApplicationResponse>> response =
//                new ApiResponse<>(
//                        200,
//                        "Success get all credit applications",
//                        data);
//
//        return ResponseEntity.ok(response);
//    }
    @GetMapping
    public ResponseEntity<ApiResponse<List<CreditApplicationResponse>>> getAll(
            @RequestParam(required = false) String status) {

        List<CreditApplicationResponse> applications;

        if (status != null && !status.isBlank()) {
            applications = creditApplicationService.getCreditApplications(status);
        } else {
            applications = creditApplicationService.getAllCreditApplications();
        }

        ApiResponse<List<CreditApplicationResponse>> response =
                new ApiResponse<>(
                        200,
                        "Success get credit applications",
                        applications
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{creditApplicationId}/summary")
    public ResponseEntity<ApiResponse<CreditApplicationSummaryResponse>> getCreditApplicationSummary(@PathVariable Long creditApplicationId){
        CreditApplicationSummaryResponse summary = creditApplicationService.getCreditApplicationSummary(creditApplicationId);

        if(summary == null){
            throw new NotFoundException("Credit Application Not Found with id : "+ creditApplicationId);
        }
        ApiResponse<CreditApplicationSummaryResponse> response =
                new ApiResponse<>(
                        200,
                        "Success get credit applications summary",
                        summary
                );

        return ResponseEntity.ok(response);
    }
}
