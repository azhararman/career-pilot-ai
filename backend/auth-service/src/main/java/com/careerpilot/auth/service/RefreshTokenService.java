package com.careerpilot.auth.service;

import com.careerpilot.auth.entity.RefreshToken;
import com.careerpilot.auth.entity.User;

public interface RefreshTokenService {
    RefreshToken createRefreshToken(User user);
    RefreshToken verifyRefreshToken(String token);
}
