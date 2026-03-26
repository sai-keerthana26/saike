package com.aicms.clientmanagement.service.impl;

import com.aicms.clientmanagement.dto.AdvisorLoginRequestDto;
import com.aicms.clientmanagement.dto.AdvisorSignupRequestDto;
import com.aicms.clientmanagement.dto.AuthResponseDto;
import com.aicms.clientmanagement.entity.Advisor;
import com.aicms.clientmanagement.repository.AdvisorRepository;
import com.aicms.clientmanagement.security.AuthTokenService;
import com.aicms.clientmanagement.service.AdvisorAuthService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AdvisorAuthServiceImpl implements AdvisorAuthService {

    private final AdvisorRepository advisorRepository;
    private final AuthTokenService authTokenService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AdvisorAuthServiceImpl(AdvisorRepository advisorRepository, AuthTokenService authTokenService) {
        this.advisorRepository = advisorRepository;
        this.authTokenService = authTokenService;
    }

    @Override
    public AuthResponseDto signup(AdvisorSignupRequestDto requestDto) {
        String email = requestDto.getEmail().trim().toLowerCase();
        if (advisorRepository.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Advisor already exists with this email");
        }

        Advisor advisor = new Advisor();
        advisor.setFullName(requestDto.getFullName().trim());
        advisor.setEmail(email);
        advisor.setPasswordHash(passwordEncoder.encode(requestDto.getPassword()));
        Advisor savedAdvisor = advisorRepository.save(advisor);

        String token = authTokenService.createToken(savedAdvisor.getId());
        return new AuthResponseDto(token, savedAdvisor.getFullName(), savedAdvisor.getEmail());
    }

    @Override
    public AuthResponseDto login(AdvisorLoginRequestDto requestDto) {
        String email = requestDto.getEmail().trim().toLowerCase();
        Advisor advisor = advisorRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));

        boolean passwordMatches = passwordEncoder.matches(requestDto.getPassword(), advisor.getPasswordHash());
        if (!passwordMatches) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }

        String token = authTokenService.createToken(advisor.getId());
        return new AuthResponseDto(token, advisor.getFullName(), advisor.getEmail());
    }
}
