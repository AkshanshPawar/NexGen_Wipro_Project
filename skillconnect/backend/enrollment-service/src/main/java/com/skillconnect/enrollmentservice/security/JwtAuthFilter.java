package com.skillconnect.enrollmentservice.security;
import io.jsonwebtoken.*; import io.jsonwebtoken.security.Keys;
import jakarta.servlet.*; import jakarta.servlet.http.*;
import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Component; import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException; import java.nio.charset.StandardCharsets;
@Component
public class JwtAuthFilter extends OncePerRequestFilter {
  private final String secret;
  public JwtAuthFilter(@Value("${app.jwt.secret}") String s){secret=s;}
  protected void doFilterInternal(HttpServletRequest req,HttpServletResponse res,FilterChain chain) throws ServletException,IOException {
   String h=req.getHeader("Authorization");
   if(h!=null && h.startsWith("Bearer ")) try {
    Claims c=Jwts.parser().verifyWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8))).build().parseSignedClaims(h.substring(7)).getPayload();
    req.setAttribute("userId",((Number)c.get("userId")).longValue()); req.setAttribute("role",c.get("role")); req.setAttribute("email",c.getSubject());
   } catch(Exception ignored) { }
   chain.doFilter(req,res);
  }
}
