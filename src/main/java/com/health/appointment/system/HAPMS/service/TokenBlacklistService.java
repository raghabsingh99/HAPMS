package com.health.appointment.system.HAPMS.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class TokenBlacklistService {
    private final StringRedisTemplate redisTemplate;

    private String key(String jti){
        return "blacklist:jti"+jti;
    }
    public void blacklist(String jti, Duration ttl){
        redisTemplate.opsForValue().set(key(jti),"1",ttl);
    }
    public boolean isBlacklisted(String jti){
        return Boolean.TRUE.equals(redisTemplate.hasKey(jti));
    }
}
