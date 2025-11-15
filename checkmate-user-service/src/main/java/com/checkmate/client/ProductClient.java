package com.checkmate.client;


import io.quarkus.oidc.token.propagation.common.AccessToken;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@Path("/api/products")
@RegisterRestClient(configKey = "product-api")
@AccessToken
public interface ProductClient {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    List<Object> getAll();
}
