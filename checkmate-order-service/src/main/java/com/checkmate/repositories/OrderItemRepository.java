package com.checkmate.repositories;

import com.checkmate.models.OrderItem;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class OrderItemRepository implements PanacheRepository<OrderItem> {

    /**
     * Get all order items
     */
    public List<OrderItem> getAllItems() {
        return listAll();
    }

    /**
     * Get order items by order ID
     */
    public List<OrderItem> getItemsByOrderId(Long orderId) {
        return list("orderId", orderId);
    }

    /**
     * Get order item by ID
     */
    public OrderItem getItemById(Long id) {
        return findById(id);
    }

    /**
     * Add new order item
     */
    @Transactional
    public OrderItem addOrderItem(OrderItem item) {
        persist(item);
        return item;
    }

    /**
     * Update order item
     */
    @Transactional
    public OrderItem updateOrderItem(OrderItem item) {
        if (item.getId() != null && findById(item.getId()) != null) {
            return getEntityManager().merge(item);
        }
        return null;
    }

    /**
     * Delete order item
     */
    @Transactional
    public boolean deleteOrderItem(Long id) {
        return deleteById(id);
    }

    /**
     * Delete all items for an order
     */
    @Transactional
    public long deleteItemsByOrderId(Long orderId) {
        return delete("orderId", orderId);
    }

    /**
     * Get items by product ID
     */
    public List<OrderItem> getItemsByProductId(Long productId) {
        return list("productId", productId);
    }
}