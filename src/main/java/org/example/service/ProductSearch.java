package org.example.service;

import java.util.List;
import org.example.model.Product;
import org.example.model.ProductQuery;

public interface ProductSearch {
    List<Product> search(ProductQuery query);
}
