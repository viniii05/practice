package com.tcs.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegistrationDto {

    private String username;

    private String password;

    private String fullName;
    
    private String email;
    
   private long number;
}

