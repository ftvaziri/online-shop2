package org.example.model;

import java.util.Comparator;

/** Each sort option carries its own comparator (OCP: a new sort = a new constant, no switch to edit). */
public enum ProductSort {
    NAME_ASC(Comparator.comparing(Product::name, String.CASE_INSENSITIVE_ORDER)),
    PRICE_ASC(Comparator.comparing(Product::price)),
    PRICE_DESC(Comparator.comparing(Product::price).reversed()),
    RATING_DESC(Comparator.comparingDouble(Product::averageRating).reversed());

    private final Comparator<Product> comparator;

    ProductSort(Comparator<Product> comparator) { this.comparator = comparator; }

    public Comparator<Product> comparator() { return comparator; }
}
