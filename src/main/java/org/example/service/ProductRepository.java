package org.example.service;

import java.util.List;
import java.util.Optional;
import org.example.model.Product;
import org.example.model.ProductId;

public interface ProductRepository {
    Optional<Product> findById(ProductId id);
    List<Product> findAll();
    void save(Product product);
}
