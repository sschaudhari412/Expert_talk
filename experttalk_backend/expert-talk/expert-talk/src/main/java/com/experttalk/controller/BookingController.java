package com.experttalk.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.experttalk.dto.SessionResponse;
import com.experttalk.entity.Session;
import com.experttalk.entity.User;
import com.experttalk.service.SessionService;
import com.experttalk.service.UserService;

@RestController
@RequestMapping("/users/bookings")
public class BookingController {

    private final SessionService sessionService;
    private final UserService userService;

    public BookingController(SessionService sessionService, UserService userService) {
        this.sessionService = sessionService;
        this.userService = userService;
    }

    @PostMapping("/package/{packageId}")
    public ResponseEntity<SessionResponse> bookSession(
            Authentication authentication,
            @PathVariable Long packageId) {

        User user = userService.getByEmail(authentication.getName());
        Session session = sessionService.bookSession(user.getId(), packageId);

        return ResponseEntity.ok(
                sessionService.mapToResponse(session)
        );
    }
}
