package com.AuthService.service;

import com.AuthService.dto.CreateUserRequest;
import com.AuthService.dto.CreateUserResponse;
import com.AuthService.dto.LoginRequest;
import com.AuthService.dto.LoginResponse;
import com.AuthService.dto.ResetPasswordRequest;

public interface AuthService {

	CreateUserResponse  createUser(CreateUserRequest request);

    LoginResponse login(LoginRequest request);

    void resetPassword(ResetPasswordRequest request);
}
