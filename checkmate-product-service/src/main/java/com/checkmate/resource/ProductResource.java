package com.checkmate.resource;

import com.checkmate.model.Product;
import jakarta.annotation.security.RolesAllowed;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/api/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    @GET
    @RolesAllowed({"user", "admin"})
    public List<Product> getAllProducts() {
        return Product.listAll();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({"user", "admin"})
    public Product getProduct(@PathParam("id") Long id) {
        return Product.findById(id);
    }

    @POST
    @Transactional
    @RolesAllowed("admin")
    public void addProduct(Product product) {
        product.persist();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    @RolesAllowed("admin")
    public void updateProduct(@PathParam("id") Long id, Product updated) {
        Product product = Product.findById(id);
        if (product == null) {
            throw new NotFoundException();
        }
        product.name = updated.name;
        product.price = updated.price;
        product.stock = updated.stock;
        product.minPlayers = updated.minPlayers;
        product.maxPlayers = updated.maxPlayers;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    @RolesAllowed("admin")
    public void deleteProduct(@PathParam("id") Long id) {
        Product product = Product.findById(id);
        if (product != null) {
            product.delete();
        }
    }
}

