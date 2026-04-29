package com.mycompany.client_server_coursework;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Database {
    public static Map<String, Room> rooms = new ConcurrentHashMap<>();
    public static Map<String, Sensor> sensors = new ConcurrentHashMap<>();

    static {
        rooms.put("R1", new Room("R1", "Main Lab", 30));
        rooms.put("R2", new Room("R2", "Lecture Theatre", 150));
        
        sensors.put("S1", new Sensor("S1", "Temperature", "enabled", 22.0, "R1"));
        sensors.put("S2", new Sensor("S2", "CO2", "enabled", 2.0, "R2"));
    }
}