package org.example.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.example.model.Product;
import org.example.model.ProductId;

public class InMemoryProductRepository implements ProductRepository {
    private final Map<ProductId, Product> products = new LinkedHashMap<>();

    @Override public Optional<Product> findById(ProductId id) { return Optional.ofNullable(products.get(id)); }
    @Override public List<Product> findAll() { return List.copyOf(products.values()); }
    @Override public void save(Product product) { products.put(product.id(), product); }
}
