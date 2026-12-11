package com.codewithkanye;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class Main {

    public static void main(String[] args) {

        HttpClient client = HttpClient.newHttpClient();

        try {

            // Build GET request
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(
                        "https://jsonplaceholder.typicode.com/posts/1"
                    ))
                    .timeout(Duration.ofSeconds(10))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            // Send request
            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            // Read status code
            int statusCode = response.statusCode();

            System.out.println("========== API RESPONSE ==========");

            System.out.println("Status Code: " + statusCode);

            // Handle response
            if (statusCode >= 200 && statusCode < 300) {

                System.out.println("Request successful!");

                System.out.println("Response Body:");
                System.out.println(response.body());

            } else {

                System.out.println("Request failed!");

                System.out.println("Error Details:");
                System.out.println(response.body());
            }

        } catch (IOException e) {

            System.out.println("Network error: " + e.getMessage());

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println("Request interrupted.");
        }
    }
}
