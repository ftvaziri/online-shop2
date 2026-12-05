package org.example.service;

import org.example.model.Product;
import org.example.model.ProductQuery;

public class CategoryFilter implements ProductFilter {
    @Override
    public boolean accepts(Product p, ProductQuery q) {
        return q.category() == null || q.category().equals(p.categoryId());
    }
}
