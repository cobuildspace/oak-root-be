package org.example.shop.repository;

import org.example.shop.model.Product;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    @EntityGraph(attributePaths = {"category", "images"})
    @Override
    List<Product> findAll();
    
    @EntityGraph(attributePaths = {"category", "images"})
    @Override
    java.util.Optional<Product> findById(Long id);
    
    List<Product> findByCategoryId(Long categoryId);
}