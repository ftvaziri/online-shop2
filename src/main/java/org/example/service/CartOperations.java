package org.example.service;

import java.math.BigDecimal;
import java.util.List;
import org.example.model.CartLine;
import org.example.model.ProductId;
import org.example.model.Quantity;

public interface CartOperations {
    void addToCart(ProductId id, Quantity quantity);
    List<CartLine> viewCart();
    BigDecimal subtotal();
    void changeQuantity(ProductId id, Quantity newQuantity);
    void removeFromCart(ProductId id);
}
