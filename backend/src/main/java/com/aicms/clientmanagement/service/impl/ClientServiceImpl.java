package com.aicms.clientmanagement.service.impl;

import com.aicms.clientmanagement.dto.ClientRequestDto;
import com.aicms.clientmanagement.dto.ClientResponseDto;
import com.aicms.clientmanagement.entity.AuditLog;
import com.aicms.clientmanagement.entity.Client;
import com.aicms.clientmanagement.enums.AuditActionType;
import com.aicms.clientmanagement.enums.RiskLevel;
import com.aicms.clientmanagement.exception.ResourceNotFoundException;
import com.aicms.clientmanagement.repository.AuditLogRepository;
import com.aicms.clientmanagement.repository.ClientRepository;
import com.aicms.clientmanagement.service.ClientService;
import com.aicms.clientmanagement.service.RiskClassificationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final AuditLogRepository auditLogRepository;
    private final RiskClassificationService riskClassificationService;

    public ClientServiceImpl(
            ClientRepository clientRepository,
            AuditLogRepository auditLogRepository,
            RiskClassificationService riskClassificationService
    ) {
        this.clientRepository = clientRepository;
        this.auditLogRepository = auditLogRepository;
        this.riskClassificationService = riskClassificationService;
    }

    @Override
    @Transactional
    public ClientResponseDto createClient(ClientRequestDto requestDto) {
        Client client = mapToEntity(requestDto);
        client.setRiskLevel(riskClassificationService.classifyRisk(requestDto));
        Client savedClient = clientRepository.save(client);
        saveAuditLog(AuditActionType.CREATE, savedClient.getId(), "Client created");
        return mapToResponse(savedClient);
    }

    @Override
    @Transactional
    public ClientResponseDto updateClient(Long id, ClientRequestDto requestDto) {
        Client existingClient = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found for id: " + id));

        existingClient.setName(requestDto.getName());
        existingClient.setAge(requestDto.getAge());
        existingClient.setIncome(requestDto.getIncome());
        existingClient.setInvestmentAmount(requestDto.getInvestmentAmount());
        existingClient.setRiskPreference(requestDto.getRiskPreference());
        existingClient.setRiskLevel(riskClassificationService.classifyRisk(requestDto));

        Client savedClient = clientRepository.save(existingClient);
        saveAuditLog(AuditActionType.UPDATE, savedClient.getId(), "Client updated");
        return mapToResponse(savedClient);
    }

    @Override
    @Transactional
    public void deleteClient(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found for id: " + id));
        clientRepository.delete(client);
        saveAuditLog(AuditActionType.DELETE, id, "Client deleted");
    }

    @Override
    @Transactional(readOnly = true)
    public ClientResponseDto getClientById(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found for id: " + id));
        return mapToResponse(client);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientResponseDto> getClients(String name, RiskLevel riskLevel) {
        List<Client> clients;
        boolean hasName = name != null && !name.trim().isEmpty();
        boolean hasRisk = riskLevel != null;

        if (hasName && hasRisk) {
            clients = clientRepository.findByNameContainingIgnoreCaseAndRiskLevel(name.trim(), riskLevel);
        } else if (hasName) {
            clients = clientRepository.findByNameContainingIgnoreCase(name.trim());
        } else if (hasRisk) {
            clients = clientRepository.findByRiskLevel(riskLevel);
        } else {
            clients = clientRepository.findAll();
        }

        return clients.stream().map(this::mapToResponse).toList();
    }

    private Client mapToEntity(ClientRequestDto dto) {
        Client client = new Client();
        client.setName(dto.getName());
        client.setAge(dto.getAge());
        client.setIncome(dto.getIncome());
        client.setInvestmentAmount(dto.getInvestmentAmount());
        client.setRiskPreference(dto.getRiskPreference());
        return client;
    }

    private ClientResponseDto mapToResponse(Client client) {
        ClientResponseDto response = new ClientResponseDto();
        response.setId(client.getId());
        response.setName(client.getName());
        response.setAge(client.getAge());
        response.setIncome(client.getIncome());
        response.setInvestmentAmount(client.getInvestmentAmount());
        response.setRiskPreference(client.getRiskPreference());
        response.setRiskLevel(client.getRiskLevel());
        return response;
    }

    private void saveAuditLog(AuditActionType actionType, Long clientId, String description) {
        AuditLog auditLog = new AuditLog();
        auditLog.setActionType(actionType);
        auditLog.setClientId(clientId);
        auditLog.setActionDescription(description);
        auditLog.setTimestamp(LocalDateTime.now());
        auditLogRepository.save(auditLog);
    }
}
