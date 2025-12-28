package com.AuthService.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateUserResponse {

    private String status;   // SUCCESS / FAILED
    private String message;
}
