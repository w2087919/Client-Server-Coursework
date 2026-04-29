package com.mycompany.client_server_coursework;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;
import java.net.URI;

public class Client_Server_Coursework {
    public static final String BASE_URI = "http://localhost:8080/api/v1";
    public static void main(String[] args) throws Exception{
    final ResourceConfig rc = new ResourceConfig().packages("com.mycompany.client_server_coursework").register(EntryPoint.class);
    final HttpServer server = GrizzlyHttpServerFactory.createHttpServer(URI.create(BASE_URI), rc);
        
        System.out.println("Server has started, API is at: " + BASE_URI);
        System.out.println("Press Enter to stop");
        System.in.read();
        server.shutdownNow();
    }
}
