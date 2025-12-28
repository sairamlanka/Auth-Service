package com.AuthService.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {

    private String status;   // SUCCESS / PASSWORD_RESET_REQUIRED / FAILED
    private String message;

    // JWT token (to be added later)
    private String token;
}
