package com.AuthService.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateUserRequest {

    private String userId;        // teacherId
    private String userType;    // TEACHER
    private String schoolId;
    private String email;

    private String tempPassword; // plain temp password (one-time use)
}
