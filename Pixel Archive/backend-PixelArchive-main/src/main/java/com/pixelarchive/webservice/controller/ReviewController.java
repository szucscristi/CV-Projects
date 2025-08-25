
package com.pixelarchive.webservice.controller;

import com.pixelarchive.webservice.dto.ReviewDTO;
import com.pixelarchive.webservice.dto.ReviewRequest;
import com.pixelarchive.webservice.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ReviewController {

    private final ReviewService service;

    public ReviewController(ReviewService service) {
        this.service = service;
    }


    @GetMapping("/games/{gameId}/reviews")
    public List<ReviewDTO> getForGame(@PathVariable Long gameId) {
        return service.getReviewsForGame(gameId);
    }


    @PostMapping("/games/{gameId}/reviews")
    public ResponseEntity<ReviewDTO> postReview(
            @PathVariable Long gameId,
            @Valid @RequestBody ReviewRequest body,
            Principal principal
    ) {
        if (principal == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        ReviewDTO created = service.createReview(
                principal.getName(),
                gameId,
                body.getContent()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }


    @PutMapping("/reviews/{reviewId}")
    public ReviewDTO editReview(
            @PathVariable Long reviewId,
            @Valid @RequestBody ReviewRequest body,
            Principal principal
    ) {
        if (principal == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        return service.updateReview(
                principal.getName(),
                reviewId,
                body.getContent()
        );
    }


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/reviews/{reviewId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReview(@PathVariable Long reviewId) {
        service.deleteReviewByAdmin(reviewId);
    }


    @GetMapping("/users/{username}/reviews")
    public List<ReviewDTO> getMyReviews(
            @PathVariable String username,
            Principal principal
    ) {
        if (principal == null || !principal.getName().equals(username)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        return service.getReviewsByUser(username);
    }
}
