package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Se suele desactivar para facilitar pruebas en APIs REST
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/**", "/login", "/registro", "/css/**").permitAll() // Rutas públicas 
                .anyRequest().authenticated() // El resto de rutas MVC requiere estar logueado 
            )
            .formLogin(form -> form
                .loginPage("/login") // Ruta MVC para el formulario 
                .defaultSuccessUrl("/pedidos", true) // Al entrar, vamos al listado 
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login")
            );

        return http.build();
    }
}