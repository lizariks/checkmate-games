package com.checkmate.repositories;

import com.checkmate.models.Order;
import com.checkmate.models.OrderStatus;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class OrderRepository implements PanacheRepository<Order> {

    /**
     * Get all orders
     */
    public List<Order> getAllOrders() {
        return listAll();
    }

    /**
     * Get orders by customer ID
     */
    public List<Order> getOrdersByCustomerId(Long customerId) {
        return list("customerId", customerId);
    }

    /**
     * Get order by ID
     */
    public Order getOrderById(Long id) {
        return findById(id);
    }

    /**
     * Create new order
     */
    @Transactional
    public Order addOrder(Order order) {
        persist(order);
        return order;
    }

    /**
     * Update order status
     */
    @Transactional
    public Order updateOrderStatus(Long id, OrderStatus status) {
        Order order = findById(id);
        if (order != null) {
            order.setStatus(status);
            persist(order);
        }
        return order;
    }

    /**
     * Update entire order
     */
    @Transactional
    public Order updateOrder(Order order) {
        if (order.getId() != null && findById(order.getId()) != null) {
            return getEntityManager().merge(order);
        }
        return null;
    }

    /**
     * Delete order
     */
    @Transactional
    public boolean deleteOrder(Long id) {
        return deleteById(id);
    }

    /**
     * Get orders by status
     */
    public List<Order> getOrdersByStatus(OrderStatus status) {
        return list("status", status);
    }
}