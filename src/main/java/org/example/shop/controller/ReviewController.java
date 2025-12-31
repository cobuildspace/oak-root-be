package org.example.shop.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.shop.dto.ReviewDto;
import org.example.shop.model.Review;
import org.example.shop.service.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;

    @GetMapping("/latest")
    public ResponseEntity<List<ReviewDto>> getTop6LatestReviews() {
        return ResponseEntity.ok(reviewService.getTop6LatestReviews());
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Review>> getReviewsByProductId(@PathVariable Long productId) {
        return ResponseEntity.ok(reviewService.getReviewsByProductId(productId));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<Review>> getReviewsByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(reviewService.getReviewsByUserId(userId));
    }

    @PostMapping("/{userId}/{productId}")
    public ResponseEntity<Review> createReview(@Valid @RequestBody ReviewDto review, @PathVariable Long userId, @PathVariable Long productId) {
       return ResponseEntity.ok(reviewService.addReview(userId, productId, review.toReview()));
    }


}
