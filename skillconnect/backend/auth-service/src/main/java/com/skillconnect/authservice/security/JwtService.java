package com.skillconnect.authservice.security;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
@Service
public class JwtService {
 private final SecretKey key;
 public JwtService(@Value("${app.jwt.secret}") String secret){ this.key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); }
 public String generate(Long id,String email,String role){ long now=System.currentTimeMillis(); return Jwts.builder().subject(email).claim("userId",id).claim("role",role).issuedAt(new Date(now)).expiration(new Date(now+86400000)).signWith(key).compact(); }
}
