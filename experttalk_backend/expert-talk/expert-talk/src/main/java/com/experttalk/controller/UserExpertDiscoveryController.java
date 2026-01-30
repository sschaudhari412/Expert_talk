package com.experttalk.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.experttalk.dto.ExpertSummaryResponse;
import com.experttalk.service.UserExpertDiscoveryService;

@RestController
@RequestMapping("/users/experts")
public class UserExpertDiscoveryController {

    private final UserExpertDiscoveryService discoveryService;

    public UserExpertDiscoveryController(UserExpertDiscoveryService discoveryService) {
        this.discoveryService = discoveryService;
    }

    // ===================== ALL EXPERTS =====================

    @GetMapping
    public ResponseEntity<List<ExpertSummaryResponse>> getAllExperts() {
        return ResponseEntity.ok(discoveryService.getAllExperts());
    }

    // ===================== BY CATEGORY =====================

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<ExpertSummaryResponse>> getByCategory(
            @PathVariable Long categoryId) {

        return ResponseEntity.ok(
                discoveryService.getExpertsByCategory(categoryId)
        );
    }
}
