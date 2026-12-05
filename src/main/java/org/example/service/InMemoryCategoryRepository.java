package org.example.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.example.model.Category;
import org.example.model.CategoryId;

public class InMemoryCategoryRepository implements CategoryRepository {
    private final Map<CategoryId, Category> categories = new LinkedHashMap<>();

    @Override public boolean exists(CategoryId id) { return categories.containsKey(id); }
    @Override public List<Category> findAll() { return List.copyOf(categories.values()); }
    @Override public void save(Category category) { categories.put(category.id(), category); }
}
