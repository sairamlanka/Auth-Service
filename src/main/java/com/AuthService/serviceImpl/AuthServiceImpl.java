package com.AuthService.serviceImpl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.AuthService.dto.CreateUserRequest;
import com.AuthService.dto.CreateUserResponse;
import com.AuthService.dto.LoginRequest;
import com.AuthService.dto.LoginResponse;
import com.AuthService.dto.ResetPasswordRequest;
import com.AuthService.entity.AuthValidator;
import com.AuthService.entity.UserCredentialEntity;
import com.AuthService.repository.UserCredentialRepository;
import com.AuthService.service.AuthService;

import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserCredentialRepository credentialRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthValidator authValidator;

    /* ============================
       Create User
       ============================ */

    @Override
    public CreateUserResponse createUser(CreateUserRequest request) {

        try {
            authValidator.validateCreateUser(request);

            boolean exists =
                    credentialRepository.existsByUserIdAndSchoolIdAndUserType(
                            request.getUserId(),
                            request.getSchoolId(),
                            request.getUserType()
                    );

            if (exists) {
                return CreateUserResponse.builder()
                        .status("FAILED")
                        .message("User credentials already exist")
                        .build();
            }

            UserCredentialEntity credential =
                    UserCredentialEntity.builder()
                            .userId(request.getUserId())
                            .userType(request.getUserType())
                            .schoolId(request.getSchoolId())
                            .email(request.getEmail())
                            .passwordHash(
                                    passwordEncoder.encode(
                                            request.getTempPassword()
                                    )
                            )
                            .passwordExpired(true)
                            .accountStatus("ACTIVE")
                            .build();

            credentialRepository.save(credential);

            return CreateUserResponse.builder()
                    .status("SUCCESS")
                    .message("User created successfully")
                    .build();

        } catch (Exception ex) {

            return CreateUserResponse.builder()
                    .status("FAILED")
                    .message(ex.getMessage())
                    .build();
        }
    }

    /* ============================
       Login
       ============================ */

    @Override
    public LoginResponse login(LoginRequest request) {

        authValidator.validateLogin(request);

        UserCredentialEntity credential =
                credentialRepository
                        .findByUserIdAndSchoolId(
                                request.getUserId(),
                                request.getSchoolId()
                        )
                        .orElseThrow(() ->
                                new ValidationException(
                                        "Invalid credentials"
                                )
                        );

        authValidator.validateAccountActive(credential);

        boolean matches =
                passwordEncoder.matches(
                        request.getPassword(),
                        credential.getPasswordHash()
                );

        if (!matches) {
            throw new ValidationException(
                    "Invalid credentials"
            );
        }

        if (credential.isPasswordExpired() ||
                credential.getPasswordExpiryDate().isBefore(
                        java.time.LocalDate.now()
                )) {

            return LoginResponse.builder()
                    .status("PASSWORD_RESET_REQUIRED")
                    .message("Password reset required")
                    .build();
        }

        return LoginResponse.builder()
                .status("SUCCESS")
                .message("Login successful")
                .build();
    }

    /* ============================
       Reset Password (First Login)
       ============================ */

    @Override
    public void resetPassword(ResetPasswordRequest request) {

        authValidator.validateResetPassword(request);

        UserCredentialEntity credential =
                credentialRepository
                        .findByUserIdAndSchoolId(
                                request.getUserId(),
                                request.getSchoolId()
                        )
                        .orElseThrow(() ->
                                new ValidationException(
                                        "Invalid user"
                                )
                        );

        boolean matches =
                passwordEncoder.matches(
                        request.getOldPassword(),
                        credential.getPasswordHash()
                );

        if (!matches) {
            throw new ValidationException(
                    "Old password is incorrect"
            );
        }

        credential.setPasswordHash(
                passwordEncoder.encode(request.getNewPassword())
        );
        credential.setPasswordExpired(false);
        credential.setPasswordExpiryDate(
                java.time.LocalDate.now().plusMonths(3)
        );

        credentialRepository.save(credential);
    }
}
