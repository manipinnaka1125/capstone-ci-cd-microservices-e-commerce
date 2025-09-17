package com.ecommerce.customerservice.service;

import com.ecommerce.customerservice.model.Customer;
import com.ecommerce.customerservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class CustomerService {
    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public Customer register(Customer customer) {
        return repository.save(customer);
    }

    public Customer login(String email, String password) {
        Customer customer = repository.findByEmail(email);
        if (customer != null && customer.getPassword().equals(password)) {
            return customer;
        }
        return null;
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer updateCustomer(Long id, Map<String, String> updates) {
        Optional<Customer> optionalCustomer = repository.findById(id);
        if (optionalCustomer.isPresent()) {
            Customer customer = optionalCustomer.get();
            if (updates.containsKey("name")) customer.setName(updates.get("name"));
            if (updates.containsKey("email")) customer.setEmail(updates.get("email"));
            if (updates.containsKey("address")) customer.setAddress(updates.get("address"));
            // You can also allow password updates if needed
            return repository.save(customer);
        }
        return null;
    }

    public void deleteCustomer(Long id) {
        repository.deleteById(id);
    }
}
