package com.risjad.springdemo.service;

import com.risjad.springdemo.entity.Customer;

import java.util.List;

public interface CustomerService {
    List<Customer> findAll();
    Customer findById(Long Id);
}
