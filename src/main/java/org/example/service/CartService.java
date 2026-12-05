package org.example.service;

import java.math.BigDecimal;
import java.util.List;
import org.example.model.Cart;
import org.example.model.CartLine;
import org.example.model.Product;
import org.example.model.ProductId;
import org.example.model.Quantity;

public class CartService implements CartOperations {
    private final CurrentUserProvider session;
    private final ProductLookup catalog;
    private final CartRepository carts;

    public CartService(CurrentUserProvider session, ProductLookup catalog, CartRepository carts) {
        this.session = session;
        this.catalog = catalog;
        this.carts = carts;
    }

    @Override
    public void addToCart(ProductId id, Quantity quantity) {
        Cart cart = cartOfCurrentUser();
        Product p = catalog.productDetails(id);
        requireStock(p, Math.addExact(cart.quantityOf(id), quantity.value()));
        cart.addProduct(p, quantity);
    }

    @Override public List<CartLine> viewCart() { return cartOfCurrentUser().lines(); }

    @Override public BigDecimal subtotal() { return cartOfCurrentUser().itemsSubtotal(); }

    @Override
    public void changeQuantity(ProductId id, Quantity newQuantity) {
        Cart cart = cartOfCurrentUser();
        if (cart.quantityOf(id) == 0) throw new ServiceException("Product is not in the cart");
        requireStock(catalog.productDetails(id), newQuantity.value());
        cart.setQuantity(id, newQuantity);
    }

    @Override public void removeFromCart(ProductId id) { cartOfCurrentUser().removeProduct(id); }

    private void requireStock(Product p, int wanted) {
        if (wanted > p.stock()) throw new ServiceException("Insufficient stock (available: " + p.stock() + ")");
    }

    private Cart cartOfCurrentUser() { return carts.findOrCreate(session.requireLoggedIn().id()); }
}
