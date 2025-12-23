package com.tcs.entity;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
public class User  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String password;

    private String fullName;
    
    private String email;
    
    private Long number;
    // Other fields like email, phone number, etc.

   

   
}
