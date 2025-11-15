package com.checkmate.client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import io.quarkus.oidc.token.propagation.common.AccessToken;

import java.util.List;

@Path("/api/customers")
@RegisterRestClient(configKey = "customer-api")
@AccessToken
public interface CustomerClient {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    List<Object> getAll();
}