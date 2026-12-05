package org.example.service;

import org.example.model.Product;
import org.example.model.ProductQuery;

public class ActiveOnlyFilter implements ProductFilter {
    @Override public boolean accepts(Product p, ProductQuery q) { return p.isActive(); }
}
