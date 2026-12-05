package org.example.model;

/** Mutable cart abstraction. No longer knows its concrete implementation (DIP). */
public interface Cart extends CartView {
    void addProduct(Product product, Quantity quantity);
    void setQuantity(ProductId id, Quantity quantity);
    void removeProduct(ProductId id);
    void clear();
}
