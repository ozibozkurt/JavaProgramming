package org.example;

//import org.springframework.http.HttpStatus;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.ZonedDateTime;
//
//@RestController
//@RequestMapping("/healthcheck")
//public class HealthcheckController {
//
//    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
//    public ResponseEntity<String> getHealthCheck(@RequestParam(value = "format", required = false) String format) {
//        if (format == null || (!format.equals("short") && !format.equals("full"))) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .body("{\"error\": \"Bad Request\"}");
//        }
//
//        if (format.equals("short")) {
//            return ResponseEntity.ok()
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .body("{\"status\": \"OK\"}");
//        } else {
//            ZonedDateTime currentTime = ZonedDateTime.now();
//            String response = String.format(
//                    "{\"currentTime\": \"%s\", \"status\": \"OK\"}", currentTime.toString());
//
//            return ResponseEntity.ok()
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .body(response);
//        }
//    }
//
//    @PutMapping
//    public ResponseEntity<Void> putNotAllowed() {
//        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).build();
//    }
//
//    @PostMapping
//    public ResponseEntity<Void> postNotAllowed() {
//        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).build();
//    }
//
//    @DeleteMapping
//    public ResponseEntity<Void> deleteNotAllowed() {
//        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).build();
//    }
//}
//

    /*
    Task 3
You are given a part of Spring MVC application and your task is to build new RESTful web controller.
You should implement two variants of reading the /healthcheck resource using JSON as the response data format:

Method to read simple healthcheck
A request to GET /healthcheck?format=short should return a simple message:
{ "status": "OK" }



Method to read detailed healthcheck
A request to GET /healthcheck?format=full should return the application status and current time (formatted as an ISO 8601 string):
{ "currentTime": "2018-06-06T21:59:32Z", "status": "OK" }



Other requirements and hints
- Performance is not assessed; focus on correctness and code quality.
- Your service is expected to handle only GET method. Other methods should return 405 status.
- If parameters' values do not match the specified possible values or if no parameter is present, you should return HTTP status code 400 ("Bad Request").
- Responses should have Content-Type header with appropriate value (application/json).
- If you need to create multiple classes, you can use nested classes or define multiple classes in one source file.
- You can use only the following libraries (and their dependencies):
- Java SE 8
- Spring Boot Starter Web (3.5.0)


 English Explanation
Task 1 is about collecting visit counts from multiple microservices. You're given several maps containing user IDs and visit statistics,
and you need to merge them into one final map that shows the total visit count for each user. You also have to skip invalid or missing data.

Task 2 asks you to build a fluent-style URL builder in Java. You create a class that lets users construct URLs step by step,
like choosing http or https, setting host and port, adding paths and query parameters, and finally building the complete URL.

🇹🇷 Türkçe Açıklama
Task 1, birden fazla mikroservisten gelen ziyaret sayılarını toplamakla ilgili.
Sana içinde kullanıcı ID'leri ve ziyaret bilgileri olan map'ler veriliyor.
Görevin, bu verileri birleştirerek her kullanıcı için toplam ziyaret sayısını gösteren tek bir map oluşturmak.
 Geçersiz veya eksik verileri atlaman gerekiyor.

Task 2, Java'da akıcı tarzda bir URL oluşturucu sınıfı yazmanı istiyor.
Kullanıcıların adım adım URL oluşturmasına olanak sağlayan bir sınıf yazıyorsun: http/https seçimi,
host ve port ekleme, yol ve sorgu parametreleri tanımlama, ardından tamamlanmış URL’yi üretme.


     */


