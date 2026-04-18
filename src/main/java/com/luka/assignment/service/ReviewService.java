package com.luka.assignment.service;

import com.luka.assignment.entity.Review;
import com.luka.assignment.repository.ReviewRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {

    private static final Logger logger = LoggerFactory.getLogger(ReviewService.class);

    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public Review save(Review review) {
        logger.info("Saving review by author: {}", review.getAuthor());
        return reviewRepository.save(review);
    }
}