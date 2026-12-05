package org.example.service;

import java.util.List;
import org.example.model.Category;
import org.example.model.CategoryId;
import org.example.model.Product;

public interface CategoryBrowser {
    List<Category> categories();
    List<Product> productsInCategory(CategoryId id);
}
