package com.health.appointment.system.HAPMS.service;

import com.health.appointment.system.HAPMS.Repository.RefreshTokenRepository;
import com.health.appointment.system.HAPMS.entity.RefreshToken;
import com.health.appointment.system.HAPMS.entity.User;
import com.health.appointment.system.HAPMS.exception.BusinessRuleException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    private final RefreshTokenRepository refreshTokenRepository;

    public RefreshToken create(User user){
        String token = UUID.randomUUID().toString() + UUID.randomUUID().toString();
        Instant exp = Instant.now().plus(14, ChronoUnit.DAYS);

        return refreshTokenRepository.save(RefreshToken.builder()
                .token(token)
                .user(user)
                .expiresAt(exp)
                .revoked(false)
                .build());
    }

    public RefreshToken validate(String token) throws BusinessRuleException {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                .orElseThrow(()-> new BusinessRuleException("Invalid refresh token"));
        if(refreshToken.isRevoked()) throw new BusinessRuleException("Refresh token revoked");
        if(refreshToken.getExpiresAt().isBefore(Instant.now())) throw new BusinessRuleException("Refresh token expired");

        return refreshToken;
    }

    public void revoke(String token) throws BusinessRuleException {
        RefreshToken refreshToken= validate(token);
        refreshToken.setRevoked(true);
        refreshTokenRepository.save(refreshToken);
    }
}
