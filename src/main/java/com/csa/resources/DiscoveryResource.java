package com.csa.resources;

import java.util.HashMap;
import java.util.Map;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/")
public class DiscoveryResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDiscovery() {
        Map<String, Object> info = new HashMap<>();
        info.put("version", "v1");
        info.put("description", "SmartCampus Sensor & Room Management API");
        info.put("contact", "tashitha@smartcampus.edu");

        Map<String, String> resources = new HashMap<>();
        resources.put("rooms", "localhost:8081/SmartCampus/api/v1/rooms");
        resources.put("sensors", "localhost:8081/SmartCampus/api/v1/sensors");
        info.put("resources", resources);

        return Response.ok(info).build();
    }
}
