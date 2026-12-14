package com.codewithkanye;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        ApiClient apiClient = new ApiClient();

        try {
            int postId = 5;

            System.out.println("Fetching post: " + postId);

            Post post = apiClient.getPostById(postId);

            System.out.println("\n========== POST DETAILS ==========");
            System.out.println("Post ID: " + post.getId());
            System.out.println("User ID: " + post.getUserId());
            System.out.println("Title: " + post.getTitle());
            System.out.println("Body: " + post.getBody());

        } catch (IOException e) {

            System.out.println("API communication error: "
                    + e.getMessage());

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            System.out.println("Request was interrupted.");
        }
    }
}