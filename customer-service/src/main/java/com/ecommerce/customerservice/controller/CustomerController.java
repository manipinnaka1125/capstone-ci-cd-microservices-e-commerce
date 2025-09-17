package com.ecommerce.customerservice.controller;

import com.ecommerce.customerservice.model.Customer;
import com.ecommerce.customerservice.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
@CrossOrigin

@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public Customer register(@RequestBody Customer customer) {
        return service.register(customer);
    }

    @PostMapping("/login")
    public String login(@RequestBody Customer customer) {
        Customer loggedIn = service.login(customer.getEmail(), customer.getPassword());
        if (loggedIn != null) {
            return "Login successful! Welcome " + loggedIn.getName();
        }
        return "Invalid email or password!";
    }

    @GetMapping
    public List<Customer> getAll() {
        return service.getAllCustomers();
    }

    // --- DELETE endpoint for deletion ---
    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        service.deleteCustomer(id);
        return "Customer deleted successfully!";
    }

    // Optional: Add PUT for editing inline (needed if using table editing)
    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable Long id, @RequestBody Map<String, String> updates) {
        return service.updateCustomer(id, updates);
    }
}
