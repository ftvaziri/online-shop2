package org.example.model;

public record ProductId(String value) {
    public ProductId {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("Invalid product id");
    }
}
