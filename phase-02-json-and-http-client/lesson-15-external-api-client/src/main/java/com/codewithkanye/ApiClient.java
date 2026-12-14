package com.codewithkanye;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ApiClient {

    private static final String BASE_URL =
            "https://jsonplaceholder.typicode.com";

    private final HttpClient client;
    private final ObjectMapper mapper;

    public ApiClient() {
        this.client = HttpClient.newHttpClient();
        this.mapper = new ObjectMapper();
    }

    public String getAllPosts()
            throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/posts"))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() >= 200
                && response.statusCode() < 300) {
            return response.body();
        }

        throw new IOException(
                "API request failed. Status: "
                        + response.statusCode()
        );
    }


public Post getPostById(int postId)
        throws IOException, InterruptedException {

    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/posts/" + postId))
            .header("Accept", "application/json")
            .GET()
            .build();

    HttpResponse<String> response = client.send(
            request,
            HttpResponse.BodyHandlers.ofString()
    );

    if (response.statusCode() >= 200
            && response.statusCode() < 300) {

        return mapper.readValue(response.body(), Post.class);
    }

    throw new IOException(
            "Unable to retrieve post. Status: "
                    + response.statusCode()
    );
}


    public List<Post> getAllPostsAsObjects()
            throws IOException, InterruptedException {

        String json = getAllPosts();

        return mapper.readValue(
                json,
                new TypeReference<List<Post>>() {}
        );
    }
    
}