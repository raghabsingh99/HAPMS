package com.health.appointment.system.HAPMS.controller;

import com.health.appointment.system.HAPMS.dto.request.LoginRequest;
import com.health.appointment.system.HAPMS.dto.request.LogoutRequest;
import com.health.appointment.system.HAPMS.dto.request.RefreshRequest;
import com.health.appointment.system.HAPMS.dto.request.RegisterRequest;
import com.health.appointment.system.HAPMS.dto.response.AuthResponse;
import com.health.appointment.system.HAPMS.exception.BusinessRuleException;
import com.health.appointment.system.HAPMS.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthServiceController {

    private final AuthService authService;

    @PostMapping("/register")
    public void register(@Valid @RequestBody RegisterRequest request) throws BusinessRuleException {
        authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) throws BusinessRuleException {
        return  authService.login(request);
    }

    @PostMapping("/refresh")
    public AuthResponse refresh(@RequestBody RefreshRequest req) throws BusinessRuleException {
        return authService.refresh(req.getRefreshToken());
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(
            @Valid@RequestBody LogoutRequest request,
            @RequestHeader(value = "Authorization",required = false) String authHeader
            ) throws BusinessRuleException {
        authService.logout(request.getRefreshToken(),authHeader);
        return ResponseEntity.ok("Logged out");
    }
}
