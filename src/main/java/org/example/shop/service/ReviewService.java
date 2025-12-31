package org.example.shop.service;


import lombok.RequiredArgsConstructor;
import org.example.shop.dto.ReviewDto;
import org.example.shop.model.Review;
import org.example.shop.repository.ReviewRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;

    public List<ReviewDto> getTop6LatestReviews() {
        Pageable pageable = PageRequest.of(0, 6, Sort.by(Sort.Direction.DESC, "createdAt"));
        Page<Review> reviewPage = reviewRepository.findAllByOrderByCreatedAtDesc(pageable);
        
        return reviewPage.getContent().stream()
                .map(Review::toReviewDto)
                .collect(Collectors.toList());
    }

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
