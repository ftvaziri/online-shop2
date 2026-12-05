package org.example.service;

import java.util.Collection;
import java.util.List;
import org.example.model.Product;
import org.example.model.ProductQuery;

/** Filters and sorts products. Knows nothing about storage or about concrete filters. */
public class ProductSearchEngine {
    private final List<ProductFilter> filters;

    public ProductSearchEngine(List<ProductFilter> filters) { this.filters = List.copyOf(filters); }

    public List<Product> search(Collection<Product> candidates, ProductQuery query) {
        return candidates.stream()
                .filter(p -> filters.stream().allMatch(f -> f.accepts(p, query)))
                .sorted(query.sort().comparator().thenComparing(Product::name, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }
}
