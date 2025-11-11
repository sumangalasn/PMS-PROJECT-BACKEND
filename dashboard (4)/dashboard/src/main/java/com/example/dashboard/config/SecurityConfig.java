package com.example.dashboard.config;

import com.example.dashboard.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/login",
                                "/api/auth/signup",
                                "/api/auth/**",
                                "/api/admin/projects/**",
                                "/api/admin/clients/**",
                                "/api/admin/sticky-notes/**",
                                "/api/admin/payments/**",
                                "/api/admin/tasks/**",
                                "/api/admin/invoices/**",
                                "/api/admin/estimates/**",
                                "/api/admin/employees/**",
                                "/api/admin/expenses/**",
                                "/api/admin/notices/**",
                                "/api/admin/task-reports/**",
                                "/api/admin/time-logs/**",
                                "/api/admin/events/**",
                                "/api/admin/tickets/**",
                                "/api/admin/time-log-report/**",
                                "/api/admin/notices").permitAll()


                        .anyRequest().authenticated()
                )
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((req, res, e) ->
                                res.sendError(401, "Unauthorized"))
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
    @Bean
    public UserDetailsService userDetailsService(UserRepository userRepo) {
        return username -> userRepo.findByUsername(username)
                .map(user -> org.springframework.security.core.userdetails.User
                        .withUsername(user.getUsername())
                        .password(user.getPassword()) // must be encoded
                        .roles(String.valueOf(user.getRole()))

                        .build()
                )
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }
}
