package com.experttalk.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.experttalk.dto.RatingRequest;
import com.experttalk.dto.RatingResponse;
import com.experttalk.entity.User;
import com.experttalk.service.RatingService;
import com.experttalk.service.UserService;

@RestController
@RequestMapping("/user/ratings")
public class RatingController {

    private final RatingService ratingService;
    private final UserService userService;

    public RatingController(
            RatingService ratingService,
            UserService userService) {
        this.ratingService = ratingService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<RatingResponse> submit(
            Authentication authentication,
            @Validated @RequestBody RatingRequest request) {

        String email = authentication.getName();
        User user = userService.getByEmail(email);

        RatingResponse response =
                ratingService.submitRating(user, request);

        return ResponseEntity.ok(response);
    }
}
