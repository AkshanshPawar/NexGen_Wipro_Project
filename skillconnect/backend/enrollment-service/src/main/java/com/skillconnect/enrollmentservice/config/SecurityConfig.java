package com.skillconnect.enrollmentservice.config;
import com.skillconnect.enrollmentservice.security.JwtAuthFilter;
import org.springframework.context.annotation.*; import org.springframework.security.config.annotation.web.builders.HttpSecurity; import org.springframework.security.web.*; import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter; import org.springframework.web.cors.*; import java.util.List;
@Configuration
public class SecurityConfig {
 @Bean SecurityFilterChain chain(HttpSecurity http,JwtAuthFilter filter)throws Exception{return http.csrf(c->c.disable()).cors(c->c.configurationSource(cors())).addFilterBefore(filter,UsernamePasswordAuthenticationFilter.class).authorizeHttpRequests(a->a.anyRequest().permitAll()).build();}
 @Bean CorsConfigurationSource cors(){CorsConfiguration c=new CorsConfiguration();c.setAllowedOrigins(List.of("http://localhost:5173"));c.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));c.setAllowedHeaders(List.of("*"));UrlBasedCorsConfigurationSource s=new UrlBasedCorsConfigurationSource();s.registerCorsConfiguration("/**",c);return s;}
}
