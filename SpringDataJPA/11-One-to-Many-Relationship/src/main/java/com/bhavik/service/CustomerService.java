package com.bhavik.service;

import com.bhavik.entity.Customer;

public interface CustomerService {
    public Customer saveCustomer(Customer customer);
    public Customer findCustomerById(Long id);
    public void deleteCustomerById(Long id);
}
