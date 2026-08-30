package com.ideasorganizer.backend.service;

import com.ideasorganizer.backend.model.RefreshToken;
import com.ideasorganizer.backend.model.User;

public interface RefreshTokenService {

    RefreshToken createRefreshToken(User user);

    RefreshToken verifyAndRotate(String token);

    void revoke(String token);
}
