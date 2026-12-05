package org.example.cli;

import java.math.BigDecimal;
import org.example.model.CategoryId;
import org.example.model.ProductQuery;
import org.example.model.ProductSort;
import org.example.service.ProductSearch;

public class SearchCommand implements ConsoleCommand {
    private final ConsoleIO io;
    private final ProductSearch search;
    private final ProductPrinter printer;

    public SearchCommand(ConsoleIO io, ProductSearch search, ProductPrinter printer) {
        this.io = io; this.search = search; this.printer = printer;
    }

    @Override public String label() { return "Search products"; }

    @Override
    public void execute() {
        ProductQuery q = ProductQuery.all().withKeyword(io.ask("Keyword (blank=any): "));
        String cat = io.ask("Category id (blank=any): ");
        if (!cat.isBlank()) q = q.withCategory(new CategoryId(cat.trim()));
        String min = io.ask("Min price (blank=none): "), max = io.ask("Max price (blank=none): ");
        q = q.withPriceRange(min.isBlank() ? null : new BigDecimal(min), max.isBlank() ? null : new BigDecimal(max));
        String s = io.ask("Sort: 1 name, 2 price asc, 3 price desc, 4 rating [1]: ");
        q = q.withSort(switch (s) { case "2" -> ProductSort.PRICE_ASC; case "3" -> ProductSort.PRICE_DESC;
                                    case "4" -> ProductSort.RATING_DESC; default -> ProductSort.NAME_ASC; });
        printer.print(search.search(q));
    }
}
