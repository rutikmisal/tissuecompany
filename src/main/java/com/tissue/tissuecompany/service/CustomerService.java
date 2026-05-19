package com.tissue.tissuecompany.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tissue.tissuecompany.entity.Customer;
import com.tissue.tissuecompany.repository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    // Save Customer
    public Customer saveCustomer(Customer customer) {
        java.util.Optional<Customer> existing = customerRepository.findByMobile(customer.getMobile());
        if (existing.isPresent()) {
            return existing.get();
        }

        if (customer.getTokenNumber() == null || customer.getTokenNumber().trim().isEmpty()) {
            customer.setTokenNumber("TEMP-" + java.util.UUID.randomUUID().toString());
            Customer saved = customerRepository.save(customer);
            saved.setTokenNumber("RM" + saved.getId());
            return customerRepository.save(saved);
        }
        return customerRepository.save(customer);
    }

    // Get All Customers
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public java.util.Optional<Customer> getCustomerByMobile(String mobile) {
        return customerRepository.findByMobile(mobile);
    }

    public java.util.Optional<Customer> getCustomerByToken(String token) {
        return customerRepository.findByTokenNumber(token);
    }
}