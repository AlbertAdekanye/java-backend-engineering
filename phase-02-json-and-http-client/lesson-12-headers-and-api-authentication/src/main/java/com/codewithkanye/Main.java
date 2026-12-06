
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

        // Build request with custom headers
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(
                    "https://httpbin.org/anything"
                ))
                .header("Accept", "application/json")
                .header("User-Agent", "Java-Backend-Engineering")
                .header("X-Course", "Java Backend Engineering")
                .header("X-Developer", "Albert Adekanye")
                .GET()
                .build();

        // Send request
        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        // Display response
        System.out.println("========== HTTP HEADERS DEMO ==========");

        System.out.println("Status Code: " + response.statusCode());

        System.out.println("Response Headers:");
        response.headers().map().forEach((name, values) ->
                System.out.println(name + ": " + values)
        );

        System.out.println("\nResponse Body:");
        System.out.println(response.body());
    }
}
