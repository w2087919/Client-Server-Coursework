package com.mycompany.client_server_coursework;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.HashMap;
import java.util.Map;

@Path("/")

public class DiscoveryResource {
    
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDiscoveryInfo() {
        Map<String, Object> discoveryData = new HashMap<>();
        
        discoveryData.put("version", "1.0.0");
        discoveryData.put("author", "Toby");
        discoveryData.put("email", "w20879196@westminster.ac.uk");
        
        Map<String, String> links = new HashMap<>();
        links.put("rooms", "/api/v1/rooms");
        links.put("sensors", "/api/v1/sensors");
        
        discoveryData.put("links", links);

        return Response.status(200).entity(discoveryData).build();
    }
}