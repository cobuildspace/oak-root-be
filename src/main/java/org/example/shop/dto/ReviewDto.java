package org.example.shop.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.example.shop.model.Review;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
public class ReviewDto {
    public String comment;
    public LocalDateTime date;
    public int rating;
    public String productImage;
    public String userProfile;
    public Review toReview() {
        Review review = new Review();
        review.setComment(comment);
        review.setCreatedAt(date);
        review.setRating(rating);

        return review;
    }
}
