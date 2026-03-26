package com.aicms.clientmanagement.controller;

import com.aicms.clientmanagement.dto.AdvisorLoginRequestDto;
import com.aicms.clientmanagement.dto.AdvisorSignupRequestDto;
import com.aicms.clientmanagement.dto.AuthResponseDto;
import com.aicms.clientmanagement.service.AdvisorAuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/advisors")
public class AdvisorAuthController {

    private final AdvisorAuthService advisorAuthService;

    public AdvisorAuthController(AdvisorAuthService advisorAuthService) {
        this.advisorAuthService = advisorAuthService;
    }

    @PostMapping("/signup")
    public ResponseEntity<AuthResponseDto> signup(@Valid @RequestBody AdvisorSignupRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(advisorAuthService.signup(requestDto));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@Valid @RequestBody AdvisorLoginRequestDto requestDto) {
        return ResponseEntity.ok(advisorAuthService.login(requestDto));
    }
}
