package org.example.shop.repository;

import org.example.shop.model.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByProductId(Long productId);
    List<Review> findByUserId(Long userId);
    
    @EntityGraph(attributePaths = {"product", "product.images", "user"})
    Page<Review> findAllByOrderByCreatedAtDesc(Pageable pageable);
}
