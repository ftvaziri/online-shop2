package org.example.model;

public record Category(CategoryId id, String name, String description) {
    public Category {
        if (id == null || name == null || name.isBlank() || description == null)
            throw new IllegalArgumentException("Invalid category");
    }
}
