
package com.codewithkanye;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {

    public static void main(String[] args)
            throws IOException, InterruptedException {

        HttpClient client = HttpClient.newHttpClient();

        // -----------------------------
        // PUT REQUEST
        // -----------------------------

        String putJson = """
                {
                    "id": 1,
                    "title": "Updated Java Backend Course",
                    "body": "Learning Java backend engineering",
                    "userId": 1
                }
                """;

        HttpRequest putRequest = HttpRequest.newBuilder()
                .uri(URI.create(
                    "https://jsonplaceholder.typicode.com/posts/1"
                ))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(putJson))
                .build();

        HttpResponse<String> putResponse = client.send(
                putRequest,
                HttpResponse.BodyHandlers.ofString()
        );

        System.out.println("========== PUT REQUEST ==========");

        System.out.println("Status Code: " +
                putResponse.statusCode());

        System.out.println("Response Body:");
        System.out.println(putResponse.body());


        // -----------------------------
        // PATCH REQUEST
        // -----------------------------

        String patchJson = """
                {
                    "title": "CodeWithKanye Java Backend Journey"
                }
                """;

        HttpRequest patchRequest = HttpRequest.newBuilder()
                .uri(URI.create(
                    "https://jsonplaceholder.typicode.com/posts/1"
                ))
                .header("Content-Type", "application/json")
                .method(
                    "PATCH",
                    HttpRequest.BodyPublishers.ofString(patchJson)
                )
                .build();

        HttpResponse<String> patchResponse = client.send(
                patchRequest,
                HttpResponse.BodyHandlers.ofString()
        );

        System.out.println("\n========== PATCH REQUEST ==========");

        System.out.println("Status Code: " +
                patchResponse.statusCode());

        System.out.println("Response Body:");
        System.out.println(patchResponse.body());
    }
}
