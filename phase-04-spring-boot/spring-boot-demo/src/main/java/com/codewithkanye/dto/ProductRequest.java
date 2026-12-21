package com.codewithkanye.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProductRequest(

    @NotBlank(message = "Product name is required")
    @Size(min = 2, max = 100,
          message = "Product name must be between 2 and 100 characters")
    String name,

    @Positive(message = "Product price must be greater than zero")
    double price

) {}