package org.example.codilityTest;

//public class ThirdTask {
    /*
    The system includes a RESTful web controller, which exposes an endpoint /healthcheck.
    The controller is expected to return information in JSON format.
There are two kinds of responses this endpoint should provide:
- Short healthcheck:
- Request: GET /healthcheck?format=short
- Response:
{
  "status": "OK"
}
- Full healthcheck:
- Request: GET /healthcheck?format=full
- Response:
{
  "currentTime": "2018-06-06T21:59:36Z",
  "status": "OK"
}
Additional requirements:
- Only GET requests are supported. Other methods should return HTTP status code 405.
- If the format parameter is missing or contains a value different from short or full, return HTTP status code 400.
- Responses must include the Content-Type header with value application/json.
- You can implement multiple classes in a single source file. Nested classes can be used if needed.
- Allowed libraries:
- Java 21 SE
- Spring Boot Starter Web (3.1.5)

     */
    public static void main(String[] args) {

import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;

import java.time.ZonedDateTime;

        @RestController // This means: This class is a REST API controller. It will handle HTTP requests and return JSON.
        class HealthCheckController {

            // Your solution

            @GetMapping(value = "/healthcheck")
            public void healthcheck(@RequestParam(required = false) String format) {//This method handles GET requests like /healthcheck?format=short
                //format is an optional query parameter. If the user does not give it, it will be null.
                if ("short".equalsIgnoreCase(format)) {//If format = short → Return JSON with just status.
                    return "{\"status\": \"OK\"}";
                } else if ("full".equalsIgnoreCase(format)) {//If format = full → Return JSON with status + current time (but hard-coded).
                    return "{\"status\": \"OK\", \"currentTime\": \"2015-07-27T23:36:00Z\"}";
                } else {
                    return "{\"error\": \"Invalid format\"}";//If format is missing or wrong → Return error.
                }
            }

            @PutMapping(value = "/healthcheck")//Accepts PUT requests to /healthcheck.
            public void healthcheck(@RequestParam("value") String value) {//Takes a value from the URL (like /healthcheck?value=abc) and prints it.
                System.out.println("Parametr: " + value);
                // This is not allowed in the task. Only GET requests should be supported.
            }

            @PostMapping(value = "/healthcheck")
            public void healthcheck() {
            }


    }
}
