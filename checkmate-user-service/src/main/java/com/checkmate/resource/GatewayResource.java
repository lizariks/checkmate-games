package com.checkmate.resource;


import com.checkmate.client.CustomerClient;
import com.checkmate.client.OrderClient;
import com.checkmate.client.ProductClient;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.*;

@Path("/gateway")
public class GatewayResource {

    @Inject
    @RestClient
    ProductClient productClient;

    @Inject
    @RestClient
    CustomerClient customerClient;

    @Inject
    @RestClient
    OrderClient orderClient;

    @GET
    @Path("/summary")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed({"user", "admin"})
    public Response summary() {
        try {
            List<Object> products = productClient.getAll();
            List<Object> customers = customerClient.getAll();
            List<Object> orders = orderClient.getAll();

            Map<String, Object> result = new HashMap<>();
            result.put("products", products);
            result.put("customers", customers);
            result.put("orders", orders);

            return Response.ok(result).build();
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return Response.status(500).entity(error).build();
        }
    }
}
