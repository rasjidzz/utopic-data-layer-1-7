package com.risjad.springdemo.service;

import java.util.List;

import com.risjad.springdemo.dao.CustomerDao;
import org.springframework.stereotype.Service;

import com.risjad.springdemo.entity.Customer;

import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService{
    private final CustomerDao customerDao;

    @Override
    @Transactional
    public Customer save(Customer customer) {
        return customerDao.save(customer);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        customerDao.deleteById(id);
    }

    @Override
    public List<Customer> findAll() {
        return customerDao.findAll();
    }

    @Override
    public List<Customer> findByFullNameBefore(String fullname) {
        return customerDao.findByFullNameBefore(fullname);
    }

    @Override
    public List<Customer> findByFullNameAfter(String fullname) {
        return customerDao.findByFullNameAfter(fullname);
    }

    @Override
    public Customer findById(Long Id) {
        return customerDao.findById(Id);
    }


}
