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

Part 1 Task 1

The default lifecycle of a JAX-RS resource class is that it has a request scoped lifecycle which means that a new instance is created everytime a request is sent and deleted once the reponse has been sent.

Part 1 Task 2

The provision of hypermedia is considered a hallmark of RESTful design becuase the API will return data and the links required to access that data. Benefits to client developers compared to static documentation are that a URL can be called by calling the root endpoint which provides a structure as the URL's get more and more specific as the API progresses.

Part 2 Task 1

The implications of returning only ID's versus returning the full room objects are that if you only return the ID's, the API isn't as usable but will have a high performance in terms of network bandwitch and client side processing but if you return the full room objects, the API will be more usable but will have a low performance. In conclusion, this is a tradeoff between usability and performance.

Part 2 Task 2

The DELETE operation is idempotent in my implementation. If a client were to mistakenly send the exact same DELETE request for a room multiple times, the first time it would delete the room but on the second time it would find that it doesn't exist and does nothing.

Part 3 Task 1

The @Consumes (MediaType.APPLICATION_JSON) annotation for POST requests filters what can be sent into the request, if the client sends data in a different format, it will be rejected.

Part 3 Task 2

The query paramater approach is generally considered superior for filtering and searching collections because it allows for multiple filters to be applied at once.

Part 4 Task 1

The architectural benefits of the Sub-Resource Locator pattern are that it's more maintainable as each class has its own purpose rather than being in one big file and the paths can be defined within each file depending on what they do.

Part 5 Task 2

HTTP 422 is often considered more semantically accurate than a standard 404 when the issue is a missing reference inside a valid JSON payload because a 422 implies that the request was sent but contains errors whilst a 404 is when it doesn't exist and the server can't find it.

Part 5 Task 4

The risks associated with exposing internal Java stack traces to external API consumers are that variable values could be gathered from an attack as well as databases that provide the data.

Part 5 Task 5

It is advantageous to use JAX-RS filters for cross-cutting concerns because you dont have to manually type the statement into every single resource method which would save time and make the project easier to maintain.
