package com.checkmate.resource;

import com.checkmate.model.Customer;
import com.checkmate.repository.CustomerRepository;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
@Path("/api/customers")
@Produces(MediaType.APPLICATION_JSON)
public class CustomerResource {
    @Inject
    CustomerRepository customerRepository;

    @GET
    @Path("/{id}")
    public Customer getCustomer(@PathParam("id") Long id) {
        return customerRepository.findById(id);
    }

    @GET
    @RolesAllowed({"user", "admin"})
    public List<Customer> listAll() {
        return customerRepository.listAll();
    }
}
