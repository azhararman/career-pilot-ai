package com.careerpilot.auth.service.impl;

import com.careerpilot.auth.config.properties.JwtProperties;
import com.careerpilot.auth.entity.RefreshToken;
import com.careerpilot.auth.entity.User;
import com.careerpilot.auth.exception.security.RefreshTokenExpiredException;
import com.careerpilot.auth.exception.security.RefreshTokenNotFoundException;
import com.careerpilot.auth.exception.security.RefreshTokenRevokedException;
import com.careerpilot.auth.repository.RefreshTokenRepository;
import com.careerpilot.auth.service.RefreshTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtProperties jwtProperties;
    public RefreshTokenServiceImpl(RefreshTokenRepository refreshTokenRepository,JwtProperties jwtProperties) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.jwtProperties = jwtProperties;
    }
    @Override
    public RefreshToken createRefreshToken(User user) {
       String token=UUID.randomUUID().toString();
        Instant expiryDate = Instant.now()
                .plusMillis(jwtProperties.refreshTokenExpiration());

        RefreshToken refreshToken = RefreshToken.create(
                token,
                expiryDate,
                user
        );

        return refreshTokenRepository.save(refreshToken);
    }
    @Override
    public RefreshToken verifyRefreshToken(String token) {

        RefreshToken refreshToken =
                refreshTokenRepository.findByToken(token)
                        .orElseThrow(() ->
                                new RefreshTokenNotFoundException());

        if (refreshToken.isRevoked()) {
            throw new RefreshTokenRevokedException();
        }

        if (refreshToken.getExpiryDate().isBefore(Instant.now())) {
            throw new RefreshTokenExpiredException();
        }

        return refreshToken;
    }
}
