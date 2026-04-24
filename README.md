SmartCampus JAX-RS REST API Coursework
5COSC022C - Client Server Architecture

SmartCampus is a REST API build using the Maven based Java. This uses jersey 2.43.
System include three main entities.

Room
Sensor
SensorReading

Rooms mention about different spaces like library, study area, classroom and etc. The sensors are IOT devices which tracks data like temperature, CO2, smoke and so on. Sensor readings are the information which sensors gathered readings about their specific

The HashMap uses as the data structure to persist the memory through HTTP requests. Not any database application used to store data. Follows DAO (Data Access Object) pattern with common GenericDAO class which uses generics that implements a BaseModel interface.

1. API Design Overview

The main architecture behind the scene is Resource -> Service -> DAO

Resources - The api resource classes which accept http requests
Services - Where the business logic is included
DAO - Where handle each entities basic methods and stores the instances

The base api index is api/v1. All the resource classes api url starts with this.

2. Step by step setup to build and run
   1. Clone the repository.

   2. Open the project in NetBeans.

   3. Configure Tomcat - Go to services tab. Right click Servers and Add Server. Select Apache Tomcat and point to your local Tomcat installation directory. Provide credentials. After finishing right click on the tomcat and start the server.

   4. Build the project - Right click on the project root and select Clean and Build

   5. Run the Server - Right click the project root and select Run. Application will deploy to Tomcat, at http://localhost:8080/SmartCampus

The discovery entry point is http://localhost:8080/SmartCampus/api/v1

3. Sample cURL Commands

Discovery entry point
curl -X GET http://localhost:8080/SmartCampus/api/v1/

List all rooms
curl -X GET http://localhost:8080/SmartCampus/api/v1/rooms

List all sensors
curl -X GET http://localhost:8080/SmartCampus/api/v1/rooms

Add new sensor readings
curl -X POST http://localhost:8080/SmartCampus/api/v1/sensors/1/readings \
-H "Content-Type: application/json" \
-d '{"value": "32"}'

Get all sensors which type is CO2
curl -X GET "http://localhost:8080/SmartCampus/api/v1/sensors?type=CO2"

4. Conceptual Coursework Report

1.Part 1

Question 1.1

For every HTTP request the JAX-RS resource class makes an instance and after the response the instance will go into the garbage collection. Since of this, the data structure for to store instances cannot be declared inside the class as it will be created and deleted as per request. To keep the persistent data among the request response sessions, a static collection of DAO (Data Access Object) can be used and share among requests. In the implementation a class named MockDatabase.java includes HashMap for each entity is present to store the instances.

Question 1.2

This allows anyone to discover the necessary endpoints using the API itself without referring to documentations. Following provided URLs inside the discovery response can navigate inside the API dynamically. The updates can be discovered and update dynamically will help with the client to run their application without breaking when the server get updated. This implication can be seen inside the DiscoveryResource class in the project. The links for rooms and sensors included in the response.

2.Part 2

Question 2.1

•Returning only IDs
The major advantage of using this approach is reduced size of the payload. The bandwidth is efficient with this but requires more follow up requests to fetch much information about a resource. This can increase the server load when many people concurrently send many requests.
•Returning Full Objects
This is client friendly since one request includes many details once. The number of requests will be reduced since of this. But the payload will be more sized. The bandwidth is not much efficient.
The conclusion is for small datasets returning full object can be fine while the larger dataset needs pagination.

Question 2.2

In the deletion process of a room does not cause issues when requesting again and again because of the service first checks whether that room exists. If the room is not found the DataNotFoundException is thrown. Also, when client tries to delete a room with assigned sensors in it, the RoomNotEmptyException is thrown. When client tries to delete a room, it will be successfully deleted if the requested room exists. The repeated requests will throw the DataNotFoundException repeatedly.

 
3.Part 3

Question 3.1

The declaration of accepting value is done by the Consumes annotation. As an example, if the request body sends JSON object, @Consumes(MediaType.APPLICATION_JSON) will allow the value to enter the method. But the headers with application/xml values will fail to enter. JAX-RS send a 415 status code which is unsupported media type. This ensures proper deserialization of incoming objects.

Question 3.2

The path segments are usually identifying resources and query parameters used for filters. Semantically the /sensors/type/CO2 is incorrect since this treat the filters as sub resources. The type of the sensor is related to the sensor, and it is not a distinct resource. Rather than sub resourcing the attributes of sensor, it is meaningful to use query parameters to filter out the sensors according to type. Another advantage is many query parameters can be applied on the same resource path to filter out instances by many queries on the same method. Using path parameters usually needs a separate @Path annotation and the code duplication.

4.Part 4

Question 4.1

In sub resource locater pattern, the resource class which is intended to use as sub resource class do not need a @Path annotation. Instead from another resource, @Path is given but no HTTP method annotation and just return the sub resource class instance. As an example, the Sensor class has its own properties and Sensor Reading class has its own properties. They are two separate classes. If we handled the sensor reading logics inside the same sensor resource class, it will be messy. When the client needs to read the sensor, client connects with Sensor resource. The Sensor Reading GET and POST method are inside the SensorReadingResource class. This sub resource pattern helps with organizing logic in separate files. Also, usable when more than one parent needs to connect with one resource.

5.Part 5

Question 5.2

Status code 422 is Unprocessable Entity and status code 404 is Not Found. 404 status code can be appeared even when the client cannot access the endpoint. But if client sends a valid JSON request body and the internal logic does not match the resource processing, server response code 404 is misleading. Since of this 422 status code clearly indicates the endpoint availability but the sent payload is unprocessable.

 
Question 5.4

Raw stack traces may expose many sensitive information about the project structure, business logics, authentication and also frameworks and versions which may include known vulnerabilities. Because of this, the attackers can easily track the server weaknesses and attempt to access data. Except custom exceptions inside the project, to cover up the raw stack trace the GenericExceptionMapper is implemented to response with a custom error message and 505 code to indicate a server error.

Question 5.5

Logging inside each file with many resource classes with methods will duplicate the many lines. Instead, the implementation follows DRY principle (Don’t Repeat Yourself). Since of this one logging logic applies automatically to requests and responses across the entire application. Manual logging can lead to mistakes but the in this implementation, the status code, request method and URI paths use to locate and identify the logs easily while providing reusability.
