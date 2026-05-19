package com.tissue.tissuecompany.controller;

import com.tissue.tissuecompany.entity.Customer;
import com.tissue.tissuecompany.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/add")
    public Customer addCustomer(@RequestBody Customer customer) {
        return customerService.saveCustomer(customer);
    }

    @GetMapping("/all")
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/mobile/{mobile}")
    public org.springframework.http.ResponseEntity<Customer> getCustomerByMobile(@PathVariable String mobile) {
        return customerService.getCustomerByMobile(mobile)
                .map(org.springframework.http.ResponseEntity::ok)
                .orElse(org.springframework.http.ResponseEntity.notFound().build());
    }

    @GetMapping("/token/{token}")
    public org.springframework.http.ResponseEntity<Customer> getCustomerByToken(@PathVariable String token) {
        return customerService.getCustomerByToken(token)
                .map(org.springframework.http.ResponseEntity::ok)
                .orElse(org.springframework.http.ResponseEntity.notFound().build());
    }
}