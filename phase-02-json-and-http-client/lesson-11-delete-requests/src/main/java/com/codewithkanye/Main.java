package com.codewithkanye;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {
  
  public static void main(String[] args) 
          throws IOException, InterruptedException {
            
    // create HTTP Client
    HttpClient client = HttpClient.newHttpClient();

    // build DELETE Client
    HttpRequest request = HttpRequest.newBuilder()
              .uri(URI.create("https://jsonplaceholder.typicode.com/posts/50"))
              .DELETE()
              .build();

    // send request
    HttpResponse<String> response = client.send(
      request, 
      HttpResponse.BodyHandlers.ofString()
    );

    // Display response
    System.out.println("====== DELETE REQUEST ======");

    System.out.println("Status Code: " + response.statusCode());

    System.out.println("Response Body: " + response.body());

    System.out.println("Response Length: " + response.body().length()
    );
  };
}
