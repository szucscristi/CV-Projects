
package com.pixelarchive.webservice.service;

import com.pixelarchive.webservice.dto.ReviewDTO;

import java.util.List;


public interface ReviewService {
    ReviewDTO createReview(String username, Long gameId, String content);
    ReviewDTO updateReview(String username, Long reviewId, String content);
    void deleteReviewByAdmin(Long reviewId);
    List<ReviewDTO> getReviewsForGame(Long gameId);
    List<ReviewDTO> getReviewsByUser(String username);
}

