package com.risjad.springdemo.rest;

import java.util.List;
import java.util.Optional;

import com.risjad.springdemo.common.NotFoundException;
import com.risjad.springdemo.service.CustomerService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.risjad.springdemo.common.ApiResponse;
import com.risjad.springdemo.dto.CreateCustomerRequest;
import com.risjad.springdemo.entity.Customer;
import com.risjad.springdemo.service.CustomerServiceImpl;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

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
    public ResponseEntity<ApiResponse<Customer>> getCustomerById(@PathVariable Long id) {

        Customer customer = customerService.findById(id);
        if (customer == null) {
            throw new NotFoundException("Customer not Found with id : " + id);
        }

        ApiResponse<Customer> response = new ApiResponse<>(
                200,
                "Success get customer",
                customer);

        return ResponseEntity.ok(response);
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<List<Customer>>> getAllCustomers() {

        ApiResponse<List<Customer>> response = new ApiResponse<>(
                200,
                "Success get all customers",
                customerService.findAll());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/search/before")
    public ResponseEntity<ApiResponse<List<Customer>>> searchBefore(@RequestParam String fullname) {
        List<Customer> customers = customerService.findByFullNameBefore(fullname);
        if (customers == null || customers.isEmpty()) {
            throw new NotFoundException("Customer not Found with name : " + fullname);
        }

        ApiResponse<List<Customer>> response = new ApiResponse<>(
                200,
                "Success get customer",
                customers);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/search/after")
    public ResponseEntity<ApiResponse<List<Customer>>> searchAfter(@RequestParam String fullname) {
        List<Customer> customers = customerService.findByFullNameAfter(fullname);
        if (customers == null || customers.isEmpty()) {
            throw new NotFoundException("Customer not Found with name : " + fullname);
        }

        ApiResponse<List<Customer>> response = new ApiResponse<>(
                200,
                "Success get customers",
                customers);

        return ResponseEntity.ok(response);
    }
    @PostMapping()
    public ResponseEntity<ApiResponse<Customer>> postCustomer(@RequestBody Customer customer) {

        Customer saved = customerService.save(customer);

        ApiResponse<Customer> response = new ApiResponse<>(
                201,
                "Customer created successfully",
                saved);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }
    @PutMapping()
    public ResponseEntity<ApiResponse<Customer>> updateCustomer(@RequestBody Customer customer) {
        Customer existingCustomer = customerService.findById(customer.getId());

        if (existingCustomer == null){
            throw new NotFoundException("Customer not found dengan id : "+ customer.getId());
        }

        Customer saved = customerService.save(customer);

        ApiResponse<Customer> response = new ApiResponse<>(
                201,
                "Customer Updated successfully",
                saved);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Customer>> deleteCustomer(@PathVariable Long id){
        Customer customerToDelete = customerService.findById(id);
        if(customerToDelete == null) {
            throw new NotFoundException("Customer not found with id : " + id);
        }

        customerService.deleteById(customerToDelete.getId());
        ApiResponse<Customer> response = new ApiResponse<>(
                200,
                "Customer deleted",
                customerToDelete
        );
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Customer>> searchByEmail(@RequestParam String email){
        Customer customer = customerService.findByEmail(email);
        if (customer == null) {
            throw new NotFoundException("Customer not Found with email : " + email);
        }

        ApiResponse<Customer> response = new ApiResponse<>(
                200,
                "Success get customer",
                customer);

        return ResponseEntity.ok(response);
    }
}

//    @PostMapping()
//    public ResponseEntity<ApiResponse<Customer>> postCustomer(@Valid @RequestBody CreateCustomerRequest customer) {
//
//        Customer saved = customerService.postCustomer(customer);
//
//        ApiResponse<Customer> response = new ApiResponse<>(
//                201,
//                "Customer created successfully",
//                saved);
//
//        return ResponseEntity.status(HttpStatus.CREATED).body(response);
//
//    }

