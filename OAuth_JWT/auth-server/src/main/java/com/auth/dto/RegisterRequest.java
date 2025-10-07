package com.auth.dto;

import jakarta.persistence.SecondaryTable;
import lombok.Data;

import java.util.Set;

@Data
public class RegisterRequest {

    private String username;

    private String password;

    private Set<String> roles;
}
