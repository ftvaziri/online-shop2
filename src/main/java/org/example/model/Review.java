package org.example.model;

public record Review(UserId author, int rating, String comment) {
    public Review {
        if (author == null || comment == null) throw new IllegalArgumentException("Invalid review");
        if (rating < 1 || rating > 5) throw new IllegalArgumentException("Rating must be 1..5");
    }
}
