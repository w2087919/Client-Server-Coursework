package com.mycompany.client_server_coursework;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.HashMap;
import java.util.Map;

public class SensorUnavailableException extends RuntimeException {
    public SensorUnavailableException(String message) {
        super(message);
    }
}

@Provider
class SensorUnavailableMapper implements ExceptionMapper<SensorUnavailableException> {

    @Override
    public Response toResponse(SensorUnavailableException exception) {
        Map<String, Object> errorBody = new HashMap<>();
        errorBody.put("error", "Forbidden");
        errorBody.put("message", "This sensor cannot accept new readings.");
        errorBody.put("code", 403);

        return Response.status(403).entity(errorBody).type(MediaType.APPLICATION_JSON).build();
    }
}