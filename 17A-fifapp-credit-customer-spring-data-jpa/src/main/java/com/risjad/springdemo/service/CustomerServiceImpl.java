package com.risjad.springdemo.service;

import java.util.List;
import java.util.Optional;

import com.risjad.springdemo.dao.CustomerDao;
import com.risjad.springdemo.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import com.risjad.springdemo.entity.Customer;

import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import javax.swing.text.html.Option;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService{
    private final CustomerDao customerDao;
    private final CustomerRepository customerRepository;

    @Override
    @Transactional
    public Customer save(Customer customer) {
//        return customerDao.save(customer);
        return customerRepository.save(customer);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        // customerDao.deleteById(id);
        customerRepository.deleteById(id);
    }

    @Override
    public Customer findByEmail(String email) {
        Optional<Customer> result = customerRepository.findByEmailUsingJpql(email);

        if(result.isPresent()){
            return result.get();
        }
        return null;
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
}
