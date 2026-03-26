package com.aicms.clientmanagement.service;

import com.aicms.clientmanagement.dto.ClientRequestDto;
import com.aicms.clientmanagement.dto.ClientResponseDto;
import com.aicms.clientmanagement.enums.RiskLevel;

import java.util.List;

public interface ClientService {
    ClientResponseDto createClient(ClientRequestDto requestDto);

    ClientResponseDto updateClient(Long id, ClientRequestDto requestDto);

    void deleteClient(Long id);

    ClientResponseDto getClientById(Long id);

    List<ClientResponseDto> getClients(String name, RiskLevel riskLevel);
}
