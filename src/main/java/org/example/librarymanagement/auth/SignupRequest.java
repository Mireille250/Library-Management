package org.example.librarymanagement.auth;

import lombok.Data;

@Data
public class SignupRequest {
    private String username;
    private String password;
}
