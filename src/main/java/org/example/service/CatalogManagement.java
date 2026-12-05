package org.example.service;

import org.example.model.Category;
import org.example.model.Product;

public interface CatalogManagement {
    void saveCategory(Category category);
    void saveProduct(Product product);
}
