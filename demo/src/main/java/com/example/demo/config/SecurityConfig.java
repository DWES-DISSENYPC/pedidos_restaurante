package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.demo.service.UsuarioDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final UsuarioDetailsService usuarioDetailsService;

    // 2. Lo inyectamos por constructor (como recomienda la UD5)
    public SecurityConfig(UsuarioDetailsService usuarioDetailsService) {
        this.usuarioDetailsService = usuarioDetailsService;
    }

@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf.disable()) // Recomendado en el temario para APIs
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/api/**", "/login", "/registro").permitAll()
            .anyRequest().authenticated() 
        )
        .formLogin(form -> form
            .loginPage("/login")
            .defaultSuccessUrl("/pedidos") 
            .permitAll()
        );
    return http.build();
}

@Bean
public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
}

@Bean
public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
    AuthenticationManagerBuilder authBuilder = 
        http.getSharedObject(AuthenticationManagerBuilder.class);
    
    authBuilder
        .userDetailsService(usuarioDetailsService) // El servicio que creaste
        .passwordEncoder(passwordEncoder());       // El encriptador BCrypt
        
    return authBuilder.build();
}

}