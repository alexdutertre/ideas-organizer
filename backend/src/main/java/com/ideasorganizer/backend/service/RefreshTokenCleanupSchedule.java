package com.ideasorganizer.backend.service;

import java.time.LocalDateTime;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ideasorganizer.backend.repository.RefreshTokenRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.jbosslog.JBossLog;

@Component
@RequiredArgsConstructor
@JBossLog
public class RefreshTokenCleanupSchedule {

    private final RefreshTokenRepository refreshTokenRepository;

    @Scheduled(cron = "0 0 3 * * *")
    @Transactional
    public void cleanupExpiredTokens() {
        int deleted = refreshTokenRepository.deleteAllExpiredBefore(LocalDateTime.now());
        
        if (deleted > 0) {
            log.info("Refresh token cleanup: " + deleted + " expired token(s) removed");
        }
    }

}
