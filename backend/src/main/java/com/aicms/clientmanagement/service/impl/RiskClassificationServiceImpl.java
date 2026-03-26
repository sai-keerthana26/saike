package com.aicms.clientmanagement.service.impl;

import com.aicms.clientmanagement.dto.ClientRequestDto;
import com.aicms.clientmanagement.enums.RiskLevel;
import com.aicms.clientmanagement.service.RiskClassificationService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class RiskClassificationServiceImpl implements RiskClassificationService {

    @Override
    public RiskLevel classifyRisk(ClientRequestDto requestDto) {
        BigDecimal income = requestDto.getIncome();
        BigDecimal investment = requestDto.getInvestmentAmount();
        String preference = requestDto.getRiskPreference().trim().toUpperCase();

        if ("HIGH".equals(preference) || investment.compareTo(income.multiply(BigDecimal.valueOf(0.8))) > 0) {
            return RiskLevel.HIGH;
        }
        if ("MEDIUM".equals(preference) || investment.compareTo(income.multiply(BigDecimal.valueOf(0.4))) > 0) {
            return RiskLevel.MEDIUM;
        }
        return RiskLevel.LOW;
    }
}
