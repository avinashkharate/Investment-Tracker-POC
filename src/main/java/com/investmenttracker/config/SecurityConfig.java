package com.investmenttracker.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Disable CSRF for REST API (stateless)
            .csrf(AbstractHttpConfigurer::disable)

            // Allow all requests for POC – no auth required
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/h2-console/**",       // H2 browser console
                    "/swagger-ui/**",       // Swagger UI
                    "/v3/api-docs/**",      // OpenAPI spec
                    "/actuator/**"          // Actuator endpoints
                ).permitAll()
                .anyRequest().permitAll()   // remove this line when adding JWT auth
            )

            // Allow H2 console to render inside an iframe
            .headers(headers -> headers
                .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin)
            );

        return http.build();
    }
}
