package org.example.cli;

import org.example.model.Category;
import org.example.model.CategoryId;
import org.example.service.CategoryBrowser;

public class CategoriesCommand implements ConsoleCommand {
    private final ConsoleIO io;
    private final CategoryBrowser browser;
    private final ProductPrinter printer;

    public CategoriesCommand(ConsoleIO io, CategoryBrowser browser, ProductPrinter printer) {
        this.io = io; this.browser = browser; this.printer = printer;
    }

    @Override public String label() { return "Categories"; }

    @Override
    public void execute() {
        for (Category c : browser.categories()) io.printf("[%s] %s - %s%n", c.id().value(), c.name(), c.description());
        String id = io.ask("Category id to list (blank=back): ");
        if (!id.isBlank()) printer.print(browser.productsInCategory(new CategoryId(id.trim())));
    }
}
