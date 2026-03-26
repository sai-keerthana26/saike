package com.aicms.clientmanagement.service;

import com.aicms.clientmanagement.dto.ClientRequestDto;
import com.aicms.clientmanagement.enums.RiskLevel;

public interface RiskClassificationService {
    RiskLevel classifyRisk(ClientRequestDto requestDto);
}
