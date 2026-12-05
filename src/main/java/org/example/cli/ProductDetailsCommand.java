package org.example.cli;

import org.example.model.Product;
import org.example.model.ProductId;
import org.example.model.Quantity;
import org.example.model.Review;
import org.example.service.CartOperations;
import org.example.service.ProductLookup;

public class ProductDetailsCommand implements ConsoleCommand {
    private final ConsoleIO io;
    private final ProductLookup catalog;
    private final CartOperations cart;

    public ProductDetailsCommand(ConsoleIO io, ProductLookup catalog, CartOperations cart) {
        this.io = io; this.catalog = catalog; this.cart = cart;
    }

    @Override public String label() { return "Product details"; }

    @Override
    public void execute() {
        Product p = catalog.productDetails(new ProductId(io.ask("Product id: ").trim()));
        io.printf("%s (%s)%n%s%nPrice: %s | %s | rating %.1f (%d reviews)%n", p.name(), p.id().value(),
                p.description(), p.price(), p.inStock() ? "in stock: " + p.stock() : "OUT OF STOCK",
                p.averageRating(), p.reviews().size());
        for (Review r : p.reviews()) io.printf("  * %d/5 - %s%n", r.rating(), r.comment());
        if (p.inStock() && io.ask("Add to cart? (y/N): ").equalsIgnoreCase("y")) {
            cart.addToCart(p.id(), new Quantity(io.askInt("Quantity: ")));
            io.println("Added to cart.");
        }
    }
}
