package com.codewithkanye.dto;

public record ProductResponse(
    Long id,
    String name,
    double price
) {}