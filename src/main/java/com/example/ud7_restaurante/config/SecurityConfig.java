package com.example.ud7_restaurante.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        // 1. DESHABILITAR CSRF (Crítico para que Postman pueda hacer POST)
        .csrf(csrf -> csrf.disable())
        
        // 2. CONFIGURAR AUTORIZACIONES
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/login", "/registro", "/error", "/css/**", "/js/**").permitAll()
            .requestMatchers("/api/**").permitAll() // Esto da paso libre a GET, POST, PUT, DELETE
            .anyRequest().authenticated()
        )
        
        // 3. CONFIGURAR FORMULARIO (Después de las autorizaciones)
        .formLogin(login -> login
            .loginPage("/login")
            .defaultSuccessUrl("/welcome", true)
            .permitAll()
        )
        
        // 4. LOGOUT
        .logout(logout -> logout
            .logoutUrl("/logout")
            .logoutSuccessUrl("/login")
        );

    return http.build();
}
}
