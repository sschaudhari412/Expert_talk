package com.experttalk.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.experttalk.dto.ExpertPackageRequest;
import com.experttalk.dto.ExpertPackageResponse;
import com.experttalk.entity.User;
import com.experttalk.service.ExpertPackageService;
import com.experttalk.service.UserService;

@RestController
@RequestMapping("/expert/packages")
public class ExpertPackageController {

    private final ExpertPackageService expertPackageService;
    private final UserService userService;

    public ExpertPackageController(
            ExpertPackageService expertPackageService,
            UserService userService) {
        this.expertPackageService = expertPackageService;
        this.userService = userService;
    }

    @PostMapping("/create")
    public ResponseEntity<ExpertPackageResponse> create(
            Authentication authentication,
            @Validated @RequestBody ExpertPackageRequest request) {

        User user = userService.getByEmail(authentication.getName());
        return ResponseEntity.ok(
                expertPackageService.createPackage(user.getId(), request)
        );
    }

    @GetMapping("/my")
    public ResponseEntity<List<ExpertPackageResponse>> getMyPackages(
            Authentication authentication) {

        User user = userService.getByEmail(authentication.getName());
        return ResponseEntity.ok(
                expertPackageService.getMyPackages(user.getId())
        );
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<ExpertPackageResponse> update(
            Authentication authentication,
            @PathVariable Long id,
            @Validated @RequestBody ExpertPackageRequest request) {

        User user = userService.getByEmail(authentication.getName());
        return ResponseEntity.ok(
                expertPackageService.updatePackage(user.getId(), id, request)
        );
    }

    @PutMapping("/{id}/enable")
    public ResponseEntity<Void> enable(
            Authentication authentication,
            @PathVariable Long id) {

        User user = userService.getByEmail(authentication.getName());
        expertPackageService.setPackageStatus(user.getId(), id, true);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/disable")
    public ResponseEntity<Void> disable(
            Authentication authentication,
            @PathVariable Long id) {

        User user = userService.getByEmail(authentication.getName());
        expertPackageService.setPackageStatus(user.getId(), id, false);
        return ResponseEntity.ok().build();
    }
}
