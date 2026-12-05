package org.example.service;

import java.util.List;
import org.example.model.Category;
import org.example.model.CategoryId;
import org.example.model.Product;
import org.example.model.ProductId;
import org.example.model.ProductQuery;

public class CatalogService implements ProductLookup, ProductSearch, CategoryBrowser, CatalogManagement {
    private final CategoryRepository categories;
    private final ProductRepository products;
    private final ProductSearchEngine engine;

    public CatalogService(CategoryRepository categories, ProductRepository products, ProductSearchEngine engine) {
        this.categories = categories;
        this.products = products;
        this.engine = engine;
    }

    @Override public void saveCategory(Category category) { categories.save(category); }

    @Override
    public void saveProduct(Product product) {
        if (!categories.exists(product.categoryId())) throw new ServiceException("Unknown category");
        products.save(product);
    }

    @Override public List<Category> categories() { return categories.findAll(); }

    @Override
    public List<Product> productsInCategory(CategoryId id) {
        if (!categories.exists(id)) throw new ServiceException("Category not found");
        return search(ProductQuery.all().withCategory(id));
    }

    @Override public List<Product> search(ProductQuery query) { return engine.search(products.findAll(), query); }

    @Override
    public Product productDetails(ProductId id) {
        return products.findById(id).filter(Product::isActive)
                .orElseThrow(() -> new ServiceException("Product not found"));
    }
}
