package com.billmaster.user.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.billmaster.user.entity.Customer;
import com.billmaster.user.repository.CustomerRepository;
import com.billmaster.user.service.CustomerService;
import com.billmaster.user.exception.CustomerNotFoundException;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

   @Override
public Customer getCustomerById(String id) {
    return customerRepository.findById(id)
            .orElseThrow(() ->
                new CustomerNotFoundException("Customer not found with id: " + id));
}

   @Override
public Customer updateCustomer(String id, Customer updated) {

    Customer existing = customerRepository.findById(id)
            .orElseThrow(() ->
                new CustomerNotFoundException("Customer not found with id: " + id));

    existing.setName(updated.getName());
    existing.setPhone(updated.getPhone());
    existing.setEmail(updated.getEmail());
    existing.setAddress(updated.getAddress());

    return customerRepository.save(existing);
}


   @Override
public void deleteCustomer(String id) {

    if (!customerRepository.existsById(id)) {
        throw new CustomerNotFoundException("Customer not found with id: " + id);
    }

    customerRepository.deleteById(id);
}

}
