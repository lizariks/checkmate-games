package com.checkmate.resource;

import com.checkmate.model.Product;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/products/html")
@Produces(MediaType.TEXT_HTML)
public class ProductPageResource {

    @Inject
    Template index; // index.html template

    @GET
    @RolesAllowed({"user", "admin"})
    public TemplateInstance viewProducts() {
        return index.data("products", Product.listAll());
    }
}
