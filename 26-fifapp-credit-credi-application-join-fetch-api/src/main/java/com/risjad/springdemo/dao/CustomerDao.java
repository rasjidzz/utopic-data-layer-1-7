package com.risjad.springdemo.dao;

import com.risjad.springdemo.entity.Customer;

import java.util.List;

public interface CustomerDao {
    List<Customer> findAll();
    Customer findById(Long id);
    List<Customer> findByFullNameBefore(String fullname);
    List<Customer> findByFullNameAfter(String fullname);
    Customer save(Customer customer);
    void deleteById(Long id);
}
