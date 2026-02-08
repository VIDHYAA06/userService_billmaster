package com.billmaster.user.service;

import java.util.List;

import com.billmaster.user.entity.Customer;

public interface CustomerService {

    Customer addCustomer(Customer customer);

    List<Customer> getAllCustomers();

    Customer getCustomerById(String id);

    Customer updateCustomer(String id, Customer customer);

    void deleteCustomer(String id);
}
