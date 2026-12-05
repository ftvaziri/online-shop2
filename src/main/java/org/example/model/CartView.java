package org.example.model;

import java.math.BigDecimal;
import java.util.List;

/** Read-only view of a cart (ISP: consumers that only read do not depend on mutators). */
public interface CartView {
    int quantityOf(ProductId id);
    BigDecimal itemsSubtotal();
    List<CartLine> lines();
    boolean isEmpty();
}
