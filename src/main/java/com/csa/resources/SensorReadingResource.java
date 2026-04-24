package com.csa.resources;

import com.csa.model.SensorReading;
import com.csa.service.SensorService;
import java.net.URI;
import java.util.List;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;

public class SensorReadingResource {

    private final String sensorId;
    private final SensorService sensorService = new SensorService();

    public SensorReadingResource(String sensorId) {
        this.sensorId = sensorId;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<SensorReading> getReadings() {
        return sensorService.getReadings(sensorId);
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addReading(SensorReading reading, @Context UriInfo uriInfo) {
        SensorReading created = sensorService.processNewReading(sensorId, reading);
        URI newReadingUri = uriInfo.getAbsolutePathBuilder().path(created.getId()).build();
        return Response.created(newReadingUri).entity(created).build();
    }
}
