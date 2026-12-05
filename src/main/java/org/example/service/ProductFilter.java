package org.example.service;

import org.example.model.Product;
import org.example.model.ProductQuery;

/** One search criterion. New criteria are added as new classes (OCP). */
public interface ProductFilter {
    boolean accepts(Product product, ProductQuery query);
}
