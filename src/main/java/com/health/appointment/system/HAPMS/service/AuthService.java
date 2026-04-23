package com.health.appointment.system.HAPMS.service;

import com.health.appointment.system.HAPMS.Repository.UserRepository;
import com.health.appointment.system.HAPMS.dto.request.LoginRequest;
import com.health.appointment.system.HAPMS.dto.request.RegisterRequest;
import com.health.appointment.system.HAPMS.dto.response.AuthResponse;
import com.health.appointment.system.HAPMS.entity.RefreshToken;
import com.health.appointment.system.HAPMS.entity.Role;
import com.health.appointment.system.HAPMS.entity.User;
import com.health.appointment.system.HAPMS.exception.BusinessRuleException;
import com.health.appointment.system.HAPMS.util.JwtUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.apache.commons.compress.harmony.pack200.Segment;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.BufferOverflowException;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final RefreshTokenService refreshTokenService;
    private final TokenBlacklistService tokenBlacklistService;


    @Transactional
    public void register(RegisterRequest request) throws BusinessRuleException {
        userRepository.findByUsername(request.getUsername()).ifPresent(user -> {
            try {
                throw new BusinessRuleException("User already exists" +request.getUsername());
            } catch (BusinessRuleException e) {
                throw new RuntimeException(e);
            }
        });

        Role role;
        try {
            role = Role.valueOf(request.getRole().toUpperCase());
        }catch (IllegalArgumentException e){
            throw new BusinessRuleException("invalid role"+request.getRole());
        }

        userRepository.save(User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .build());

    }
    public AuthResponse login(LoginRequest request) throws BusinessRuleException {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BusinessRuleException("User not found"));

        String token = jwtUtil.generateToken(request.getUsername());
        String refreshToken = refreshTokenService.create(user).getToken();

        return new AuthResponse(
                token,
                refreshToken,
                user.getUsername(),
                user.getRole().name()
        );
    }

    public AuthResponse refresh(String refreshToken) throws BusinessRuleException {
        RefreshToken savedRefreshToken = refreshTokenService.validate(refreshToken);

        User user = savedRefreshToken.getUser();
        String newAccessToken = jwtUtil.generateToken(user.getUsername());

        return new AuthResponse(
                newAccessToken,
                refreshToken,
                user.getUsername(),
                user.getRole().name()
        );
    }

    public void logout(String refreshToken,String accessToken) throws BusinessRuleException {
        refreshTokenService.revoke(refreshToken);

        if(accessToken !=null && accessToken.startsWith("Bearer ")){
            String token = accessToken.substring(7);
            String jti = jwtUtil.extractJti(token);

            long ms = jwtUtil.extractExpiration(token).getTime() -System.currentTimeMillis();
            if(ms > 0) tokenBlacklistService.blacklist(jti,java.time.Duration.ofMillis(ms));
        }
    }


}
