package com.mycompany.client_server_coursework;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.HashMap;
import java.util.Map;

public class RoomNotEmptyException extends RuntimeException {
    public RoomNotEmptyException(String message) {
        super(message);
    }
}

@Provider
class RoomNotEmptyMapper implements ExceptionMapper<RoomNotEmptyException> {

    @Override
    public Response toResponse(RoomNotEmptyException exception) {
        Map<String, String> errorBody = new HashMap<>();
        errorBody.put("error", "Conflict");
        errorBody.put("message", "This room is currently occupied by active hardware.");
        
        return Response.status(409).entity(errorBody).type(MediaType.APPLICATION_JSON).build();
    }
}