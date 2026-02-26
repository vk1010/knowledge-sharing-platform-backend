package com.knowledge.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class Credentials {
    @Email
    @NotBlank
    private String email;
    
    @NotBlank
    private String password;
}