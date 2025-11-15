package com.checkmate.resource;

import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.annotation.security.RolesAllowed;
import jakarta.annotation.security.PermitAll;
import org.eclipse.microprofile.jwt.JsonWebToken;

@Path("/")
public class HomeResource {

    @Inject
    Template index;

    @Inject
    JsonWebToken jwt;

    @Inject
    SecurityIdentity securityIdentity;

    @GET
    @Produces(MediaType.TEXT_HTML)
    @RolesAllowed({"user", "admin"})
    public TemplateInstance home() {
        System.out.println("========== HOME RESOURCE CALLED ==========");
        logUserInfo();

        String userName = getUserName();

        System.out.println("Rendering home page for user: " + userName);
        return index.data("name", userName);

    }

    @GET
    @Path("/test")
    @Produces(MediaType.TEXT_HTML)
    @RolesAllowed({"user", "admin"})
    public TemplateInstance test() {
        System.out.println("========== TEST ENDPOINT CALLED ==========");
        logUserInfo();

        String userName = getUserName();

        return index.data("name", userName);

    }

    @GET
    @Path("/public")
    @Produces(MediaType.TEXT_HTML)
    @PermitAll
    public String publicTest() {
        return "<html><body><h1>PUBLIC TEST WORKS!</h1></body></html>";
    }

    @GET
    @Path("/debug")
    @Produces(MediaType.TEXT_HTML)
    @PermitAll
    public String debug() {
        StringBuilder sb = new StringBuilder("<html><body><h1>Debug Info</h1><pre>");

        sb.append("SecurityIdentity: ").append(securityIdentity).append("\n");

        if (securityIdentity != null) {
            sb.append("Principal: ").append(securityIdentity.getPrincipal()).append("\n");
            sb.append("Anonymous: ").append(securityIdentity.isAnonymous()).append("\n");
            sb.append("Roles: ").append(securityIdentity.getRoles()).append("\n");
        }

        sb.append("\nJWT: ").append(jwt).append("\n");

        if (jwt != null) {
            try {
                sb.append("JWT Name: ").append(jwt.getName()).append("\n");
                sb.append("JWT Subject: ").append(jwt.getSubject()).append("\n");
                sb.append("JWT Claims: ").append(jwt.getClaimNames()).append("\n");
            } catch (Exception e) {
                sb.append("JWT Error: ").append(e.getMessage()).append("\n");
            }
        }

        sb.append("</pre></body></html>");
        return sb.toString();
    }

    private void logUserInfo() {
        System.out.println("Security Identity: " + securityIdentity);

        if (securityIdentity != null) {
            System.out.println("  Anonymous: " + securityIdentity.isAnonymous());
            System.out.println("  Principal: " + securityIdentity.getPrincipal());
            System.out.println("  Roles: " + securityIdentity.getRoles());
        }

        System.out.println("JWT: " + jwt);

        if (jwt != null) {
            try {
                System.out.println("  JWT Name: " + jwt.getName());
                System.out.println("  JWT Subject: " + jwt.getSubject());
                System.out.println("  JWT preferred_username: " + jwt.getClaim("preferred_username"));
            } catch (Exception e) {
                System.out.println("  JWT Error: " + e.getMessage());
            }
        }

        System.out.println("==========================================");
    }

    private String getUserName() {
        String userName = "Guest";

        try {
            if (jwt != null && jwt.getClaim("preferred_username") != null) {
                userName = jwt.getClaim("preferred_username").toString();
                System.out.println("Got username from JWT: " + userName);
            } else if (securityIdentity != null && securityIdentity.getPrincipal() != null) {
                userName = securityIdentity.getPrincipal().getName();
                System.out.println("Got username from SecurityIdentity: " + userName);
            }
        } catch (Exception e) {
            System.out.println("Error getting username: " + e.getMessage());
            e.printStackTrace();
        }

        return userName;
    }
}