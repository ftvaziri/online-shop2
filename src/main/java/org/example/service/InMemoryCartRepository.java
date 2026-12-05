package org.example.service;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import org.example.model.Cart;
import org.example.model.UserId;

/** The cart implementation is injected as a factory, so this class never names ShoppingCart (DIP). */
public class InMemoryCartRepository implements CartRepository {
    private final Map<UserId, Cart> carts = new HashMap<>();
    private final Supplier<Cart> cartFactory;

    public InMemoryCartRepository(Supplier<Cart> cartFactory) { this.cartFactory = cartFactory; }

    @Override public Cart findOrCreate(UserId userId) { return carts.computeIfAbsent(userId, k -> cartFactory.get()); }
}
