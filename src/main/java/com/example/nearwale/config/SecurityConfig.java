package com.example.nearwale.config;


import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .requiresChannel(channel -> channel.anyRequest().requiresInsecure()) // For local HTTP
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/public/**").permitAll() // Open public API paths
                        .anyRequest().authenticated() // Authenticate all other requests
                )
                .csrf(csrf -> csrf.disable()) // Disable CSRF for simplicity
                .addFilterBefore(jwtFilter, BasicAuthenticationFilter.class); // Add JWT filter

        return http.build();
    }
    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return web -> web.ignoring().requestMatchers(
                "/health/**",
                "/actuator/**",
                "/api/commonapi/getuikeys",
                "/swagger-ui/**"
        ); // Ignore health checks and specific API paths
    }
}