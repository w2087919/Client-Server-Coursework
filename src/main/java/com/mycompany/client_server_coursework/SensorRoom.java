package com.mycompany.client_server_coursework;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.Collection;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.DELETE;

@Path("/rooms")

public class SensorRoom {
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Collection<Room> getAllRooms() {
        return Database.rooms.values();
    }
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createRoom(Room room) {
        if (Database.rooms.containsKey(room.getId())) {
            return Response.status(409).entity("Error: Room ID " + room.getId() + " already exists.").build();
        }

        Database.rooms.put(room.getId(), room);
        return Response.status(201).entity(room).build();
    }
 
    @GET
    @Path("/{roomId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getRoomById(@PathParam("roomId") String roomId) {
        Room room = Database.rooms.get(roomId);

        if (room == null) {
            return Response.status(404).entity("Error: Room with ID " + roomId + " not found.").build();
        }

        return Response.status(200).entity(room).build();
    }
    
    @DELETE
    @Path("/{roomId}")
    public Response deleteRoom(@PathParam("roomId") String roomId) {
        Room room = Database.rooms.get(roomId);
        if (room == null) {
            return Response.status(404).entity("Error: Room " + roomId + " not found.").build();
        }

        if (room.getSensorIds() != null && !room.getSensorIds().isEmpty()) {
            return Response.status(409) .entity("Error: Room has active sensors.").build();
        }

        Database.rooms.remove(roomId);
        return Response.status(204).build();
    }
}
