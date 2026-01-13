package com.lovekmtrang.lovekmtrang.Service;

import com.lovekmtrang.lovekmtrang.DTO.LoginRequest;
import com.lovekmtrang.lovekmtrang.DTO.LoginResponse;
import org.springframework.stereotype.Service;


public interface  AuthService {
    LoginResponse login(String username, String rawPassword);
}
