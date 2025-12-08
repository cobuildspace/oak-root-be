package org.example.shop.service;


import lombok.RequiredArgsConstructor;
import org.example.shop.model.Review;
import org.example.shop.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;

    public List<Review> getReviewsByProductId(Long productId) {
        return reviewRepository.findByProductId(productId);
    }

    public List<Review> getReviewsByUserId(Long userId) {
        return reviewRepository.findByUserId(userId);
    }

    public Review addReview(Long userId, Long productId, Review review) {
        return reviewRepository.save(review);
    }
}
