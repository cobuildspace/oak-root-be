package org.example.shop.dto;

import org.example.shop.model.Review;

import java.time.LocalDateTime;

public class ReviewDto {
    public String comment;
    public LocalDateTime date;
    public Review toReview() {
        Review review = new Review();
        review.setComment(comment);
        review.setCreatedAt(date);

        return review;
    }
}
