package org.example.shop.service;

import lombok.RequiredArgsConstructor;
import org.example.shop.model.Category;
import org.example.shop.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategories() { return categoryRepository.findAll(); }

    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new RuntimeException(("Category with id " + id + " not found!")));
    }

    public Category addCategory(Category category) {
        return categoryRepository.save(category);
    }

    // TO-DO
//    public Category updateCategory(Category category) {
//    }

    public void deleteCategory(Long id) { categoryRepository.deleteById(id); }
}
