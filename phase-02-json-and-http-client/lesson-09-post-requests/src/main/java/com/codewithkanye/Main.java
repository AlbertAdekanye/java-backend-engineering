package com.codewithkanye;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {

    public static void main(String[] args)
      throws IOException, InterruptedException {

        // Create HTTP Client
        HttpClient client = HttpClient.newHttpClient();

        // Prepare JSON data
        String json = """
               {
                "title": "CodeWithKanye Backend Journey",
                "body": "Building REST APIs with Java and Spring Boot",
                "userId": 10
              }
                """;

        // Build POST request
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(
                    "https://jsonplaceholder.typicode.com/posts"
                ))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        // Send request
        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        // Display response
        System.out.println("Status Code: " + response.statusCode());

        System.out.println("Response Body: " + response.body());
        System.out.println("Response Length: " + response.body().length());
    }
}