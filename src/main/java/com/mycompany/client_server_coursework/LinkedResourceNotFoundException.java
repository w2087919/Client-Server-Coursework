package com.mycompany.client_server_coursework;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.HashMap;
import java.util.Map;

public class LinkedResourceNotFoundException extends RuntimeException {
    public LinkedResourceNotFoundException(String message) {
        super(message);
    }
}

@Provider
class LinkedResourceNotFoundMapper implements ExceptionMapper<LinkedResourceNotFoundException> {

    @Override
    public Response toResponse(LinkedResourceNotFoundException exception) {
        Map<String, Object> errorBody = new HashMap<>();
        errorBody.put("error", "Unprocessable Entity");
        errorBody.put("message", exception.getMessage());
        errorBody.put("code", 422);

        return Response.status(422).entity(errorBody).type(MediaType.APPLICATION_JSON).build();
    }
}
