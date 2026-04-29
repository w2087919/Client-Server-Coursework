package com.mycompany.client_server_coursework;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

public class SensorReadingResource {
    private String sensorId;

    public SensorReadingResource(String sensorId) {
        this.sensorId = sensorId;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPreviousReadings() {
        Sensor sensor = Database.sensors.get(sensorId);

        if (sensor == null) {
            return Response.status(404).entity("Error: Sensor not found.").build();
        }

        List<SensorReading> history = sensor.getReadings();
        return Response.status(200).entity(history).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addReading(SensorReading reading) {
        Sensor sensor = Database.sensors.get(sensorId);

        if (sensor == null) {
            return Response.status(404).entity("Error: Sensor not found.").build();
        }

        sensor.getReadings().add(reading);
        sensor.setCurrentValue(reading.getValue());

        return Response.status(201).entity(reading).build();
    }
}