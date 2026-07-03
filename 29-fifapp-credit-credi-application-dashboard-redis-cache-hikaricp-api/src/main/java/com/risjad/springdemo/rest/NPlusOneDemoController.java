package com.risjad.springdemo.rest;

import com.risjad.springdemo.dto.CreditApplicationResponse;
import com.risjad.springdemo.service.CreditApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/demo")
@RequiredArgsConstructor
public class NPlusOneDemoController
{
    private final CreditApplicationService creditApplicationService;

    @GetMapping("/n-plus-one/credi-applications")
    public List<CreditApplicationResponse> getCreditApplicationsForNPlusOneDemo(){
        return creditApplicationService.getAllCreditApplications();
    }
}
