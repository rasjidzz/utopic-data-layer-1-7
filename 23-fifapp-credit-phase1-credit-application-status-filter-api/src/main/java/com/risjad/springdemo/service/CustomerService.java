package com.risjad.springdemo.service;

import com.risjad.springdemo.dto.CreateCustomerRequest;
import com.risjad.springdemo.dto.CustomerResponse;
import com.risjad.springdemo.entity.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerService {
    List<Customer> findAll();
    List<Customer> findByFullNameBefore(String fullname);
    List<Customer> findByFullNameAfter(String fullname);
    Customer findById(Long Id);
    CustomerResponse save(CreateCustomerRequest customer);
    void deleteById(Long id);
}
