package com.checkmate.service;

import com.checkmate.models.Order;
import com.checkmate.models.OrderStatus;
import com.checkmate.models.Product;
import com.checkmate.models.Customer;
import com.checkmate.repositories.OrderRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped
public class OrderService {

    @Inject
    OrderRepository orderRepository;

    @Inject
    @RestClient
    ProductServiceClient productClient;

    @Inject
    @RestClient
    CustomerServiceClient customerClient;

    @Transactional
    public Order createOrder(List<Long> productIds, Long customerId) {
        // Validate customer exists
        Customer customer = customerClient.getCustomer(customerId);
        if (customer == null) {
            throw new RuntimeException("Customer not found: " + customerId);
        }

        // Validate all products exist
        for (Long productId : productIds) {
            Product product = productClient.getProduct(productId);
            if (product == null) {
                throw new RuntimeException("Product not found: " + productId);
            }
        }

        // Create new order
        Order order = new Order();
        order.setCustomerId(customerId);
        order.setOrderDate(LocalDateTime.now());
        order.setItemIds(productIds);
        order.setStatus(OrderStatus.PENDING);

        // Persist to database
        return orderRepository.addOrder(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.getAllOrders();
    }

    public Order getOrderById(Long id) {
        return orderRepository.getOrderById(id);
    }

    public List<Order> getOrdersByCustomer(Long customerId) {
        return orderRepository.getOrdersByCustomerId(customerId);
    }

    @Transactional
    public Order updateOrderStatus(Long id, OrderStatus status) {
        return orderRepository.updateOrderStatus(id, status);
    }

    @Transactional
    public boolean deleteOrder(Long id) {
        return orderRepository.deleteOrder(id);
    }

    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderRepository.getOrdersByStatus(status);
    }
}