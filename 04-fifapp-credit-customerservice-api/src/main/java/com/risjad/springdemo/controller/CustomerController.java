package com.risjad.springdemo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.risjad.springdemo.dto.CreateCustomerDto;
import com.risjad.springdemo.dto.CreateCustomerRequest;
import com.risjad.springdemo.entity.Customer;
import com.risjad.springdemo.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @GetMapping("/test")
    public String hello() {
        return "Hellowwww";
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    @GetMapping()
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @PostMapping()
    public Customer postCustomer(@RequestBody CreateCustomerRequest customer) {
        return customerService.postCustomer(customer);
    }

}
