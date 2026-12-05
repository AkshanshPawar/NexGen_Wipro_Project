package com.skillconnect.authservice.service;
import com.skillconnect.authservice.dto.AuthDtos.*;
import com.skillconnect.authservice.entity.User;
import com.skillconnect.authservice.repository.UserRepository;
import com.skillconnect.authservice.security.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class AuthServiceTest {
 UserRepository repo=mock(UserRepository.class); PasswordEncoder encoder=mock(PasswordEncoder.class); JwtService jwt=mock(JwtService.class);
 AuthService service=new AuthService(repo,encoder,jwt);
 @Test void successfulLogin(){User u=new User();u.setEmail("a@b.com");u.setPassword("hash");u.setRole("STUDENT");when(repo.findByEmail("a@b.com")).thenReturn(Optional.of(u));when(encoder.matches("Password1", "hash")).thenReturn(true);when(jwt.generate(any(),any(),any())).thenReturn("token");assertEquals("token",service.login(new LoginRequest("a@b.com","Password1")).token());}
 @Test void unsuccessfulLogin(){when(repo.findByEmail(anyString())).thenReturn(Optional.empty());assertThrows(ResponseStatusException.class,()->service.login(new LoginRequest("a@b.com","bad")));}
}
