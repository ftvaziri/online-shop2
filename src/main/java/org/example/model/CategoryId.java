package org.example.model;

public record CategoryId(String value) {
    public CategoryId {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("Invalid category id");
    }
}
