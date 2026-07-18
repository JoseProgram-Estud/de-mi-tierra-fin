package com.sabores.de_mi_tierra.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

                http
                                .csrf(csrf -> csrf.disable())

                                .authorizeHttpRequests(auth -> auth

                                                // PERMITIR ESTAS RUTAS
                                                .requestMatchers(
                                                                "/",
                                                                "/index.html",
                                                                "/login.html",
                                                                "/style.css",
                                                                "/**")
                                                .permitAll()
                                                .anyRequest().authenticated())

                                // LOGIN POR DEFECTO
                                .formLogin(form -> form.permitAll());

                return http.build();
        }
}