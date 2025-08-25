
package com.pixelarchive.webservice.service.impl;

import com.pixelarchive.webservice.dto.ReviewDTO;
import com.pixelarchive.webservice.entity.Review;
import com.pixelarchive.webservice.entity.UserEntity;
import com.pixelarchive.webservice.mapper.ReviewMapper;
import com.pixelarchive.webservice.repository.ReviewRepository;
import com.pixelarchive.webservice.repository.UserRepository;
import com.pixelarchive.webservice.service.ReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

@Service
@Transactional
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository repo;
    private final ReviewMapper mapper;
    private final UserRepository userRepo;  // ← nou

    public ReviewServiceImpl(ReviewRepository repo,
                             ReviewMapper mapper,
                             UserRepository userRepo) {
        this.repo      = repo;
        this.mapper    = mapper;
        this.userRepo  = userRepo;
    }

    @Override
    public ReviewDTO createReview(String username, Long gameId, String content) {
        Review r = new Review();
        r.setUsername(username);
        r.setGameId(gameId);
        r.setContent(content);
        Review saved = repo.save(r);

        ReviewDTO dto = mapper.toDto(saved);
        userRepo.findByUsername(username)
                .map(UserEntity::getDisplayName)
                .ifPresent(dto::setDisplayName);

        return dto;
    }

    @Override
    public ReviewDTO updateReview(String username, Long reviewId, String content) {
        Review r = repo.findById(reviewId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        if (!r.getUsername().equals(username)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "You can only edit your own review");
        }
        r.setContent(content);
        r.setUpdatedAt(Instant.now());
        Review saved = repo.save(r);

        ReviewDTO dto = mapper.toDto(saved);
        userRepo.findByUsername(username)
                .map(UserEntity::getDisplayName)
                .ifPresent(dto::setDisplayName);

        return dto;
    }

    @Override
    public void deleteReviewByAdmin(Long reviewId) {
        if (!repo.existsById(reviewId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        repo.deleteById(reviewId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReviewDTO> getReviewsForGame(Long gameId) {
        var reviews = repo.findByGameIdOrderByCreatedAtDesc(gameId);
        return reviews.stream().map(r -> {
            ReviewDTO dto = mapper.toDto(r);
            userRepo.findByUsername(r.getUsername())
                    .map(UserEntity::getDisplayName)
                    .ifPresent(dto::setDisplayName);
            return dto;
        }).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReviewDTO> getReviewsByUser(String username) {
        var reviews = repo.findByUsernameOrderByCreatedAtDesc(username);
        return reviews.stream().map(r -> {
            ReviewDTO dto = mapper.toDto(r);
            userRepo.findByUsername(username)
                    .map(UserEntity::getDisplayName)
                    .ifPresent(dto::setDisplayName);
            return dto;
        }).toList();
    }
}
