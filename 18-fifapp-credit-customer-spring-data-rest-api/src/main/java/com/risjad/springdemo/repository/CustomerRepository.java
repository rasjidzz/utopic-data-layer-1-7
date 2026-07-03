package com.risjad.springdemo.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.risjad.springdemo.entity.Customer;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "members")
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
