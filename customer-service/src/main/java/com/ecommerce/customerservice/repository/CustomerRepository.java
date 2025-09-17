package com.ecommerce.customerservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ecommerce.customerservice.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Customer findByEmail(String email);
}
