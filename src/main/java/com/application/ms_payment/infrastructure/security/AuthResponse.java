package com.application.ms_payment.infrastructure.security;

public record AuthResponse(String accessToken, Long expiresIn) {
}
