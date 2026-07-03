package com.risjad.springdemo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.risjad.springdemo.entity.Customer;
import com.risjad.springdemo.service.CustomerService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class SpringDemoController {
    private final CustomerService customerService;

    @GetMapping()
    public String hello() {
        return "Hellowwww";
    }

    @GetMapping("/customer/{id}")
    public Customer getRisjad(@PathVariable Long id) {
        return new Customer(
                id,
                "Risjad Shidqi",
                "3174082612020001",
                "082112570672");
    }

    @GetMapping("/customers")
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

}
