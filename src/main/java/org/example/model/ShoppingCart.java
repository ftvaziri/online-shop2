package org.example.model;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;


public class ShoppingCart implements Cart {
    private final Map<ProductId, CartLine> lines = new LinkedHashMap<>();

    public ShoppingCart() { checkRep(); }

    private void checkRep() {
        for (Map.Entry<ProductId, CartLine> e : lines.entrySet()) {
            assert e.getKey() != null && e.getValue() != null : "null entry";
            assert e.getValue().productId().equals(e.getKey()) : "key does not match product id";
        }
    }

    @Override
    public void addProduct(Product product, Quantity quantity) {
        if (product == null || quantity == null) throw new IllegalArgumentException("product/quantity required");
        CartLine old = lines.get(product.id());
        if (old == null) {
            lines.put(product.id(), new CartLine(product.id(), product.name(), product.price(), quantity));
        } else {
            lines.put(product.id(), new CartLine(old.productId(), old.name(), old.unitPrice(),
                    old.quantity().plus(quantity)));
        }
        checkRep();
    }

    @Override
    public void setQuantity(ProductId id, Quantity quantity) {
        if (id == null || quantity == null) throw new IllegalArgumentException("id/quantity required");
        CartLine old = lines.get(id);
        if (old == null) throw new NoSuchElementException("Product not in cart");
        lines.put(id, new CartLine(old.productId(), old.name(), old.unitPrice(), quantity));
        checkRep();
    }

    @Override
    public void removeProduct(ProductId id) {
        if (id == null) throw new IllegalArgumentException("id required");
        lines.remove(id);
        checkRep();
    }

    @Override
    public void clear() { lines.clear(); checkRep(); }

    @Override
    public int quantityOf(ProductId id) {
        if (id == null) throw new IllegalArgumentException("id required");
        CartLine line = lines.get(id);
        checkRep();
        return line == null ? 0 : line.quantity().value();
    }

    @Override
    public BigDecimal itemsSubtotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (CartLine l : lines.values()) total = total.add(l.lineTotal());
        return total;
    }

    @Override
    public List<CartLine> lines() { return List.copyOf(lines.values()); } // CartLine is immutable: shallow copy is safe

    @Override
    public boolean isEmpty() { return lines.isEmpty(); }
}
