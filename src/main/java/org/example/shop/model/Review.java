package org.example.shop.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.example.shop.dto.ReviewDto;

import java.time.LocalDateTime;

@Entity
@Table(name ="reviews")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    @JsonIgnoreProperties("reviews")
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties("reviews")
    private User user;

    @Column(length = 1000)
    private String comment;

    private int rating;

    private LocalDateTime createdAt;

    public ReviewDto toReviewDto() {
        ReviewDto reviewDto = new ReviewDto();
        reviewDto.comment = this.comment;
        reviewDto.rating = this.rating;
        reviewDto.date = this.createdAt;
        
        // Get product image (first image if available)
        if (this.product != null && this.product.getImages() != null && !this.product.getImages().isEmpty()) {
            reviewDto.productImage = this.product.getImages().get(0).getImageUrl();
        }
        
        // Get user profile image
        if (this.user != null) {
            reviewDto.userProfile = this.user.getProfileImageUrl();
        }
        
        return reviewDto;
    }

}
