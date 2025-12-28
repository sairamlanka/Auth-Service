package com.AuthService.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResetPasswordRequest {

    private String userId;
    private String schoolId;

    private String oldPassword;
    private String newPassword;
}
