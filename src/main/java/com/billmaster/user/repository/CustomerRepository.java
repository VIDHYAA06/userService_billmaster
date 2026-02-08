package com.billmaster.user.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.billmaster.user.entity.Customer;

public interface CustomerRepository extends MongoRepository<Customer, String> {
}
