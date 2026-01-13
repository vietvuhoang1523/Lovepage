package com.lovekmtrang.lovekmtrang.Service.ServiceImpl;

import com.lovekmtrang.lovekmtrang.DTO.LoginRequest;
import com.lovekmtrang.lovekmtrang.DTO.LoginResponse;
import com.lovekmtrang.lovekmtrang.Entity.User;
import com.lovekmtrang.lovekmtrang.Service.AuthService;
import com.lovekmtrang.lovekmtrang.Service.UserService;
import com.lovekmtrang.lovekmtrang.Until.JwtUntil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtUntil jwtUntil;
    @Override
    public LoginResponse login(String username, String rawPassword) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, rawPassword)
        );
        User u = userService.getByUsernameOrThrow(username);
        System.out.println("Authenticating user: " + username);
        String token = jwtUntil.generateToken(username);
        return new LoginResponse(token, "Bearer", u.getDisplayName());
    }
}
