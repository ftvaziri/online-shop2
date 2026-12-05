package org.example.service;

import org.example.model.Product;
import org.example.model.ProductQuery;

public class PriceRangeFilter implements ProductFilter {
    @Override
    public boolean accepts(Product p, ProductQuery q) {
        if (q.minPrice() != null && p.price().compareTo(q.minPrice()) < 0) return false;
        return q.maxPrice() == null || p.price().compareTo(q.maxPrice()) <= 0;
    }
}
