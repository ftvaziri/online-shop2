package org.example.service;

import org.example.model.Product;
import org.example.model.ProductId;

public interface ProductLookup {
    Product productDetails(ProductId id);
}
