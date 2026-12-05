package org.example.cli;

import java.util.List;
import org.example.model.CartLine;
import org.example.model.ProductId;
import org.example.model.Quantity;
import org.example.service.CartOperations;

public class CartCommand implements ConsoleCommand {
    private final ConsoleIO io;
    private final CartOperations cart;

    public CartCommand(ConsoleIO io, CartOperations cart) { this.io = io; this.cart = cart; }

    @Override public String label() { return "Cart"; }

    @Override
    public void execute() {
        printCart();
        switch (io.ask("c=change quantity, r=remove, other=back: ")) {
            case "c" -> { cart.changeQuantity(new ProductId(io.ask("Product id: ").trim()),
                    new Quantity(io.askInt("New quantity: "))); printCart(); }
            case "r" -> { cart.removeFromCart(new ProductId(io.ask("Product id: ").trim())); printCart(); }
            default -> { }
        }
    }

    private void printCart() {
        List<CartLine> lines = cart.viewCart();
        if (lines.isEmpty()) { io.println("Your cart is empty."); return; }
        for (CartLine l : lines)
            io.printf("%s | %s x %d @ %s = %s%n", l.productId().value(), l.name(), l.quantity().value(), l.unitPrice(), l.lineTotal());
        io.println("Subtotal: " + cart.subtotal());
    }
}
