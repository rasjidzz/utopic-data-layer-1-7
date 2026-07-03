package com.risjad.springdemo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.risjad.springdemo.dto.CreateCustomerRequest;
import com.risjad.springdemo.entity.Customer;

import jakarta.annotation.PostConstruct;

@Service
public class CustomerService {
    private final List<Customer> customers = new ArrayList<>();

    @PostConstruct
    public void initData() {
        customers.add(new Customer(1L, "Budi Santoso", "3174010101010001", "081234567890"));
        customers.add(new Customer(2L, "Siti Aminah", "3174010202020002", "081298765432"));
        customers.add(new Customer(3L, "Andi Pratama", "3174010303030003", "082112223333"));
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public Customer getCustomerById(Long id) {
        return customers.stream()
                .filter(customer -> customer.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer Not Found"));
    }

    public Customer postCustomer(CreateCustomerRequest customer) {
        Long newId = (long) customers.size() + 1;
        Customer newCustomer = new Customer(newId, customer.getFullName(), customer.getIdentityNumber(),
                customer.getPhoneNumber());

        customers.add(newCustomer);
        return newCustomer;
    }

}
