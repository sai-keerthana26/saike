package com.aicms.clientmanagement.dto;

public class AuthResponseDto {
    private String token;
    private String advisorName;
    private String advisorEmail;

    public AuthResponseDto(String token, String advisorName, String advisorEmail) {
        this.token = token;
        this.advisorName = advisorName;
        this.advisorEmail = advisorEmail;
    }

    public String getToken() {
        return token;
    }

    public String getAdvisorName() {
        return advisorName;
    }

    public String getAdvisorEmail() {
        return advisorEmail;
    }
}
