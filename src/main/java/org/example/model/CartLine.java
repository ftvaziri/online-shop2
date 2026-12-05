package org.example.model;

import java.math.BigDecimal;


public record CartLine(ProductId productId, String name, BigDecimal unitPrice, Quantity quantity) {
    public CartLine {
        if (productId == null || name == null || unitPrice == null || quantity == null || unitPrice.signum() < 0)
            throw new IllegalArgumentException("Invalid cart line");
    }

    public BigDecimal lineTotal() { return unitPrice.multiply(BigDecimal.valueOf(quantity.value())); }
}
