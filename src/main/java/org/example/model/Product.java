package org.example.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Product {
    private final ProductId id;
    private final String name;
    private final String description;
    private final BigDecimal price;
    private final CategoryId categoryId;
    private final int stock;
    private final boolean active;
    private final List<Review> reviews; // unmodifiable private copy

    public Product(ProductId id, String name, String description, BigDecimal price,
                   CategoryId categoryId, int stock, boolean active, List<Review> reviews) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.categoryId = categoryId;
        this.stock = stock;
        this.active = active;
        this.reviews = List.copyOf(reviews); // defensive copy, NPE on null list/elements
        checkRep();
    }

    public static Product create(ProductId id, String name, String description, BigDecimal price,
                                 CategoryId categoryId, int stock) {
        return new Product(id, name, description, price, categoryId, stock, true, List.of());
    }

    private void checkRep() {
        if (id == null || name == null || name.isBlank() || description == null
                || price == null || price.signum() < 0 || categoryId == null || stock < 0)
            throw new IllegalArgumentException("Invalid product");
    }

    public ProductId id() { return id; }
    public String name() { return name; }
    public String description() { return description; }
    public BigDecimal price() { return price; }
    public CategoryId categoryId() { return categoryId; }
    public int stock() { return stock; }
    public boolean isActive() { return active; }
    public boolean inStock() { return stock > 0; }

    public List<Review> reviews() { return Collections.unmodifiableList(reviews); }

    public double averageRating() {
        return reviews.stream().mapToInt(Review::rating).average().orElse(0.0);
    }

    public Product withStock(int newStock) {
        return new Product(id, name, description, price, categoryId, newStock, active, reviews);
    }

    public Product withReview(Review review) {
        List<Review> copy = new ArrayList<>(reviews);
        copy.add(review);
        return new Product(id, name, description, price, categoryId, stock, active, copy);
    }
}
