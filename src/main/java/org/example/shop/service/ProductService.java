package org.example.shop.service;
import lombok.RequiredArgsConstructor;
import org.example.shop.model.Category;
import org.example.shop.model.Product;
import org.example.shop.repository.CategoryRepository;
import org.example.shop.repository.ProductImageRepository;
import org.example.shop.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repo;
    private final CategoryRepository categoryRepository;
    private final ProductImageRepository imageRepository;

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product getProductById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product addProduct(Product product, Long categoryId) {
        if (categoryId != null) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            product.setCategory(category);
        }
        return repo.save(product);
    }

    public Product addProduct(Product product) {
        return repo.save(product);
    }

    public Product updateProduct(Long id, Product updated, Long categoryId) {
       Product existing = getProductById(id);
       existing.setTitle(updated.getTitle());
       existing.setDescription(updated.getDescription());
       existing.setPrice(updated.getPrice());
       existing.setStock(updated.getStock());
       existing.setIsActive(updated.getIsActive());
       if (categoryId != null) {
           Category category = categoryRepository.findById(categoryId)
                   .orElseThrow(() -> new RuntimeException("Category not found"));
           existing.setCategory(category);
       }
       return repo.save(existing);
    }

    public Product updateProduct(Long id, Product updated) {
       Product existing = getProductById(id);
       existing.setTitle(updated.getTitle());
       existing.setDescription(updated.getDescription());
       existing.setPrice(updated.getPrice());
       existing.setStock(updated.getStock());
       existing.setIsActive(updated.getIsActive());
       return repo.save(existing);
    }

    public void deleteProduct(Long id) { repo.deleteById(id); }

    public List<Product> getProductsByCategory(Long categoryId) { return repo.findByCategoryId(categoryId); }
}
