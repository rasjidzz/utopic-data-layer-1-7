package com.risjad.springdemo.service.impl;

import java.util.List;
import java.util.Optional;

import com.risjad.springdemo.dao.CustomerDao;
import com.risjad.springdemo.dto.CreateCustomerRequest;
import com.risjad.springdemo.dto.CustomerResponse;
import com.risjad.springdemo.repository.CustomerRepository;
import com.risjad.springdemo.service.CustomerService;
import org.springframework.stereotype.Service;

import com.risjad.springdemo.entity.Customer;

import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerDao customerDao;
    private final CustomerRepository customerRepository;

    @Override
    @Transactional
    public CustomerResponse save(CreateCustomerRequest customer) {
        Customer newCustomer = new Customer(
                customer.getFullName(),
                customer.getPhoneNumber(),
                customer.getEmail()
        );
        return toResponse(customerRepository.save(newCustomer));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        // customerDao.deleteById(id);
        customerRepository.deleteById(id);
    }

    @Override
    public List<Customer> findAll() {
        //return customerDao.findAll();
        return customerRepository.findAll();
    }

    @Override
    public List<Customer> findByFullNameBefore(String fullname) {
        return customerDao.findByFullNameBefore(fullname);
//        return customerRepository.findB
    }

    @Override
    public List<Customer> findByFullNameAfter(String fullname) {
         return customerDao.findByFullNameAfter(fullname);
    }

    @Override
    public Customer findById(Long id) {
        // return customerDao.findById(Id);
        Optional<Customer> customer =customerRepository.findById(id);
        if(customer.isPresent()){
            return customer.get();
        }
        return null;
    }
    private CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getPhoneNumber(),
                customer.getEmail()
        );
    }
}
