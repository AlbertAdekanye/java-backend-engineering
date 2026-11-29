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

        // Build GET request
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(
                    "https://jsonplaceholder.typicode.com/users/1"
                ))
                .GET()
                .build();

        // Send request
        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        // Display response
        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Length: " + response.body().length());

        System.out.println("Response Body:");
        System.out.println(response.body());
    }
}