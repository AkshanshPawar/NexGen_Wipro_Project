package com.skillconnect.authservice.dto;
import jakarta.validation.constraints.*;
public class AuthDtos {
 public record RegisterRequest(@NotBlank String name,@Email @NotBlank String email,@Size(min=8) String password) {}
 public record LoginRequest(@Email @NotBlank String email,@NotBlank String password) {}
 public record UserView(Long id,String name,String email,String role) {}
 public record AuthResponse(String token,UserView user) {}
}
