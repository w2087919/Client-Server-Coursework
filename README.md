Overview of API design

This API design provides a structured interface for monitoring rooms, monitoring sensors within a room, maintaining a log for previous readings of sensors, and tracking various different sensor types.

How to build the project:

1. Ensure that you have Java Development Kit 17 (JDK 17) and Apache Netbeans IDE 18 installed on your machine. The build tool should also be Maven.
2. Clone the github repository.
3. Open the project in Apache Netbeans IDE 18.
4. Install the required dependencies by right clicking the project and selecting "Clean and Build".

How to launch the server:

1. Run the project in Apache Netbeans IDE 18.
2. Copy the API link in the output window.
3. Open a browser and paste the API link.

Sample Curl Commands

1. curl -X GET http://localhost:8080/api/v1 to see the API metadata.
2. curl -X POST http://localhost:8080/api/v1/rooms to see a room that you have created.
   
        -H "Content-Type: application/json"
        -d {"id": "R1", "name": "Main Lab", "capacity": 30}
3. curl -X POST http://localhost:8080/api/v1/sensors to see a sensor that you have created.
   
        -H "Content-Type: application/json"
        -d {"id": "S2", "type": "CO2", "status": "enabled", "currentValue": 2.0, "roomId": R2"}
4. curl -X GET http://localhost:8080/api/v1/sensors?type=Temperature to see information about all sensors of type "Temperature"
5. curl -X DELETE http://localhost:8080/api/v1/rooms/R2 to delete all information about a room.

Coursework Question Answers

