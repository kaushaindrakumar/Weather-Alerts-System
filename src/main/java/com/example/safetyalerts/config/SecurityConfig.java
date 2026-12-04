package com.example.safetyalerts.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import java.util.UUID;

@Configuration
public class SecurityConfig {
    @Bean
    UserDetailsService users(@Value("${alerts.viewer.password:}") String password) {
        // Without an explicitly configured password, no usable credential is exposed.
        String effective = password.isBlank() ? UUID.randomUUID().toString() : password;
        return new InMemoryUserDetailsManager(User.withUsername("viewer")
                .password(PasswordEncoderFactories.createDelegatingPasswordEncoder().encode(effective))
                .roles("VIEWER").build());
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/stations", "/api/v1/stations/*").hasRole("VIEWER")
                        .anyRequest().denyAll())
                .httpBasic(Customizer.withDefaults())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .build();
    }
}
