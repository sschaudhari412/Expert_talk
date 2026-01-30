package com.experttalk.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.experttalk.dto.ExpertDashboardResponse;
import com.experttalk.entity.User;
import com.experttalk.service.ExpertDashboardService;
import com.experttalk.service.UserService;

@RestController
@RequestMapping("/expert/dashboard")
public class ExpertDashboardController {

    private final ExpertDashboardService dashboardService;
    private final UserService userService;

    public ExpertDashboardController(
            ExpertDashboardService dashboardService,
            UserService userService) {
        this.dashboardService = dashboardService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<ExpertDashboardResponse> getDashboard(
            Authentication authentication) {

        String email = authentication.getName();
        User expert = userService.getByEmail(email);

        ExpertDashboardResponse response =
                dashboardService.getDashboard(expert.getId());

        return ResponseEntity.ok(response);
    }
}
