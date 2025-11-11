package com.jagdamba.multistore.config;

import com.jagdamba.multistore.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // no sessions for REST APIs
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            // CORS + CSRF: disable CSRF for APIs (enable as needed)
            .cors(Customizer.withDefaults())
            .csrf(c -> c.disable())

            // exception handling: you can customize
            .authorizeHttpRequests(auth -> auth
                // public endpoints (no JWT required)
                .requestMatchers(HttpMethod.GET, "/api/v1/stores/**").permitAll()    // make GET stores public
                .requestMatchers("/api/v1/auth/**").permitAll()
                .requestMatchers("/h2-console/**", "/swagger-ui/**", "/v3/api-docs/**").permitAll()

                // user registration maybe public:
                .requestMatchers(HttpMethod.POST, "/api/v1/auth/register").permitAll()

                // everything else requires authentication
                .anyRequest().authenticated()
            );

        // If you use role checks like hasRole("ADMIN"), ensure you issue authorities like "ROLE_ADMIN"
        // Register JWT filter before the default username/password filter
        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        // Allow frames for H2 console if enabled (only for dev)
        http.headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));

        return http.build();
    }

}