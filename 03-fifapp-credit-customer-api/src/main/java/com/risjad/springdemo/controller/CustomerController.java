package com.risjad.springdemo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.risjad.springdemo.entity.Customer;
import com.risjad.springdemo.service.CustomerService;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CustomerController {
    // private final CustomerService customerService;
    private final List<Customer> customers = new ArrayList<>();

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

    // @GetMapping("/customers")
    // public List<Customer> getAllCustomers() {
    // return customerService.getAllCustomers();
    // }

    @GetMapping("/customers")
    public List<Customer> getAllCustomers() {
        this.customers.add(new Customer(1L, "Gracia Joanne", "3104112", "082112"));
        this.customers.add(new Customer(2L, "Natanael Pardedde", "3172", "0811"));
        this.customers.add(new Customer(2L, "Stevent Graciano", "3173", "0813"));
        return this.customers;
    }

}
