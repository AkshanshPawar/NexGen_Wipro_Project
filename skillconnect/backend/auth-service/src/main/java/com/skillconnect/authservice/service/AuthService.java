package com.skillconnect.authservice.service;
import com.skillconnect.authservice.dto.AuthDtos.*;
import com.skillconnect.authservice.entity.User;
import com.skillconnect.authservice.repository.UserRepository;
import com.skillconnect.authservice.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
@Service
public class AuthService {
 private final UserRepository repo; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthService(UserRepository r,PasswordEncoder e,JwtService j){repo=r;encoder=e;jwt=j;}
 public AuthResponse register(RegisterRequest req){
  if(repo.existsByEmail(req.email())) throw new ResponseStatusException(HttpStatus.CONFLICT,"Email is already registered");
  User u=new User(); u.setName(req.name().trim()); u.setEmail(req.email().toLowerCase().trim()); u.setPassword(encoder.encode(req.password())); u.setRole("STUDENT"); repo.save(u); return response(u);
 }
 public AuthResponse login(LoginRequest req){
  User u=repo.findByEmail(req.email().toLowerCase().trim()).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or password"));
  if(!encoder.matches(req.password(),u.getPassword())) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email or password");
  return response(u);
 }
 private AuthResponse response(User u){return new AuthResponse(jwt.generate(u.getId(),u.getEmail(),u.getRole()),new UserView(u.getId(),u.getName(),u.getEmail(),u.getRole()));}
}
