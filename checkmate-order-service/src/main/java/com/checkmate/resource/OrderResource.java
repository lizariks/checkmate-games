package com.checkmate.resource;

import com.checkmate.models.Order;
import com.checkmate.models.OrderStatus;
import com.checkmate.service.OrderService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderResource {

    @Inject
    OrderService orderService;

    /**
     * Get all orders
     */
    @GET
    @RolesAllowed({"user", "admin"})
    public List<Order> getOrders() {
        return orderService.getAllOrders();
    }

    /**
     * Get order by ID
     */
    @GET
    @Path("/{id}")
    @RolesAllowed({"user", "admin"})
    public Response getOrderById(@PathParam("id") Long id) {
        Order order = orderService.getOrderById(id);
        if (order == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(order).build();
    }

    /**
     * Get orders by customer ID
     */
    @GET
    @Path("/customer/{customerId}")
    public List<Order> getOrdersByCustomer(@PathParam("customerId") Long customerId) {
        return orderService.getOrdersByCustomer(customerId);
    }

    /**
     * Get orders by status
     */
    @GET
    @Path("/status/{status}")
    @RolesAllowed({"user", "admin"})
    public List<Order> getOrdersByStatus(@PathParam("status") OrderStatus status) {
        return orderService.getOrdersByStatus(status);
    }

    /**
     * Create new order
     */
    @POST
    @Path("/{customerId}")
    public Response createOrder(@PathParam("customerId") Long customerId, List<Long> productIds) {
        try {
            Order order = orderService.createOrder(productIds, customerId);
            return Response.status(Response.Status.CREATED).entity(order).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(e.getMessage())
                    .build();
        }
    }

    /**
     * Update order status
     */
    @PUT
    @Path("/{id}/status")
    @RolesAllowed("admin")
    public Response updateOrderStatus(@PathParam("id") Long id, @QueryParam("status") OrderStatus status) {
        Order order = orderService.updateOrderStatus(id, status);
        if (order == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(order).build();
    }

    /**
     * Delete order
     */
    @DELETE
    @Path("/{id}")
    @RolesAllowed("admin")
    public Response deleteOrder(@PathParam("id") Long id) {
        boolean deleted = orderService.deleteOrder(id);
        if (deleted) {
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
}