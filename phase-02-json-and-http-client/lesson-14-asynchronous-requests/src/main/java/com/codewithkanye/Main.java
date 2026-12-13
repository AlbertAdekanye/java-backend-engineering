
package com.codewithkanye;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public class Main {

    public static void main(String[] args) {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(
                    "https://httpbin.org/get?lesson=14&developer=CodeWithKanye"
                ))
                .header("Accept", "application/json")
                .GET()
                .build();

        CompletableFuture<Void> future = client.sendAsync(
                request,
                HttpResponse.BodyHandlers.ofString()
        )
        .thenApply(response -> {

            int statusCode = response.statusCode();

            if (statusCode >= 200 && statusCode < 300) {
                return "Status Code: " + statusCode
                        + "\nRequest successful!\n"
                        + response.body();
            }

            return "Request failed! Status Code: " + statusCode
                    + "\n" + response.body();
        })
        .thenAccept(result -> {
            System.out.println("========== API RESPONSE ==========");
            System.out.println(result);
        })
        .exceptionally(error -> {
            System.out.println(
                    "Request failed: " + error.getMessage()
            );
            return null;
        });

        System.out.println("HTTP request has been sent.");
        System.out.println("Main thread can continue doing other work.");

        // Wait for the demonstration to finish.
        future.join();
    }
}