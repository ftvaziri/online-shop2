package org.example.cli;

import java.util.List;
import org.example.model.Product;

public class ProductPrinter {
    private final ConsoleIO io;

    public ProductPrinter(ConsoleIO io) { this.io = io; }

    public void print(List<Product> list) {
        if (list.isEmpty()) { io.println("No products found."); return; }
        for (Product p : list)
            io.printf("[%s] %-22s %10s  %s  rating %.1f%n", p.id().value(), p.name(), p.price(),
                    p.inStock() ? "in stock" : "sold out", p.averageRating());
    }
}
