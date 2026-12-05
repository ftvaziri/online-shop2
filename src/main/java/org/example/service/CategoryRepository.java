package org.example.service;

import java.util.List;
import org.example.model.Category;
import org.example.model.CategoryId;

public interface CategoryRepository {
    boolean exists(CategoryId id);
    List<Category> findAll();
    void save(Category category);
}
