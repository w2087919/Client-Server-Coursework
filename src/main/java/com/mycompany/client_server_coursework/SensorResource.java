package com.mycompany.client_server_coursework;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Collection;

@Path("/sensors")
public class SensorResource {
    
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Collection<Sensor> getSensors(@QueryParam("type") String type) {
        
        Collection<Sensor> allSensors = Database.sensors.values();

        if (type == null || type.isEmpty()) {
            return allSensors;
        }

        return allSensors.stream().filter(s -> s.getType().equalsIgnoreCase(type)).collect(java.util.stream.Collectors.toList());
    }
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createSensor(Sensor sensor) {
        if (!Database.rooms.containsKey(sensor.getRoomId())) {
            return Response.status(422).entity("Error: Room ID " + sensor.getRoomId() + " does not exist. Cannot register sensor.").build();
        }

        if (Database.sensors.containsKey(sensor.getId())) {
            return Response.status(409).entity("Error: Sensor ID " + sensor.getId() + " already exists.").build();
        }

        Database.sensors.put(sensor.getId(), sensor);
        Database.rooms.get(sensor.getRoomId()).getSensorIds().add(sensor.getId());
        return Response.status(201).entity(sensor).build();
    }
    
    @Path("/{sensorId}/readings")
    public SensorReadingResource getReadingsResource(@PathParam("sensorId") String sensorId) {
        return new SensorReadingResource(sensorId);
    }
}