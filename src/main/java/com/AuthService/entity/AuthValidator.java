package com.AuthService.entity;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.AuthService.dto.CreateUserRequest;
import com.AuthService.dto.LoginRequest;
import com.AuthService.dto.ResetPasswordRequest;

import jakarta.validation.ValidationException;
@Component
public class AuthValidator {

    /* ============================
       Create User Validation
       ============================ */

    public void validateCreateUser(CreateUserRequest request) {

        if (request == null) {
            throw new ValidationException("CreateUserRequest cannot be null");
        }

        if (request.getUserId() == null) {
            throw new ValidationException("UserId is required");
        }

        if (isBlank(request.getUserType())) {
            throw new ValidationException("UserType is required");
        }

        if (isBlank(request.getSchoolId())) {
            throw new ValidationException("SchoolId is required");
        }

        if (isBlank(request.getTempPassword())) {
            throw new ValidationException("Temporary password is required");
        }
    }

    /* ============================
       Login Validation
       ============================ */

    public void validateLogin(LoginRequest request) {

        if (request == null) {
            throw new ValidationException("LoginRequest cannot be null");
        }

        if (request.getUserId() == null) {
            throw new ValidationException("UserId is required");
        }

        if (isBlank(request.getSchoolId())) {
            throw new ValidationException("SchoolId is required");
        }

        if (isBlank(request.getPassword())) {
            throw new ValidationException("Password is required");
        }
    }

    /* ============================
       Reset Password Validation
       ============================ */

    public void validateResetPassword(ResetPasswordRequest request) {

        if (request == null) {
            throw new ValidationException("ResetPasswordRequest cannot be null");
        }

        if (request.getUserId() == null) {
            throw new ValidationException("UserId is required");
        }

        if (isBlank(request.getSchoolId())) {
            throw new ValidationException("SchoolId is required");
        }

        if (isBlank(request.getOldPassword())) {
            throw new ValidationException("Old password is required");
        }

        if (isBlank(request.getNewPassword())) {
            throw new ValidationException("New password is required");
        }

        if (request.getNewPassword().length() <= 8) {
            throw new ValidationException(
                    "New password must be longer than 8 characters"
            );
        }
    }

    /* ============================
       Credential State Validation
       ============================ */

    public void validateAccountActive(UserCredentialEntity credential) {

        if (!"ACTIVE".equalsIgnoreCase(credential.getAccountStatus())) {
            throw new ValidationException(
                    "Account is not active"
            );
        }
    }

    public void validatePasswordExpiry(UserCredentialEntity credential) {

        if (credential.isPasswordExpired()) {
            throw new ValidationException(
                    "Password reset required"
            );
        }

        if (credential.getPasswordExpiryDate()
                .isBefore(LocalDate.now())) {

            throw new ValidationException(
                    "Password expired, reset required"
            );
        }
    }

    /* ============================
       Utility
       ============================ */

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
