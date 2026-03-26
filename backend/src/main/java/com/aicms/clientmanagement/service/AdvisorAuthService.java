package com.aicms.clientmanagement.service;

import com.aicms.clientmanagement.dto.AdvisorLoginRequestDto;
import com.aicms.clientmanagement.dto.AdvisorSignupRequestDto;
import com.aicms.clientmanagement.dto.AuthResponseDto;

public interface AdvisorAuthService {
    AuthResponseDto signup(AdvisorSignupRequestDto requestDto);

    AuthResponseDto login(AdvisorLoginRequestDto requestDto);
}
