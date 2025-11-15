package com.checkmate.repository;

import com.checkmate.model.Customer;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class CustomerRepository {
    private final List<Customer> customers = new ArrayList<>();

    public CustomerRepository() {
        customers.add(new Customer(1L, "Alice Johnson", "alice@example.com", "+380991112233"));
        customers.add(new Customer(2L, "Bob Smith", "bob@example.com", "+380992224455"));
        customers.add(new Customer(3L, "Carla Brown", "carla@example.com", "+380993336677"));
    }

    public List<Customer> listAll() {
        return customers;
    }

    public Customer findById(Long id) {
        return customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst().orElse(null);
    }
}
