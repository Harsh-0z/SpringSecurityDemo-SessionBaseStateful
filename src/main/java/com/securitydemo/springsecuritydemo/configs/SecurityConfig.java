package com.securitydemo.springsecuritydemo.configs;


import com.securitydemo.springsecuritydemo.service.CustomUserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractAuthenticationFilterConfigurer;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.session.HttpSessionEventPublisher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {


    //FILTER CHAIN rules

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth->auth
                                .requestMatchers("/auth/register").permitAll()// Open door for Login/Register
                                .requestMatchers("/admin/**").hasRole("ADMIN")// Only ADMIN role
                                .requestMatchers("/user/**").hasAnyRole("USER", "ADMIN")// USER or ADMIN
                                .anyRequest().authenticated()// Everything else needs login



                        ).formLogin(login -> login
                             .permitAll()
                             .defaultSuccessUrl("/auth/profile", true) // <--- ADD THIS LINE
                ) // Enable default Login Page
                .sessionManagement(session -> session
                        .maximumSessions(1) // Limit to 1 login per user
                        .maxSessionsPreventsLogin(true) // Block second login attempt
                );
        return http.build();

    }

    //password encoder (the lock) hashed pw
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    //auth provider which will provide the authentication using the
    //UserDetailsService + PasswordEncoder
    @Bean
    public AuthenticationProvider authenticationProvider(CustomUserService customUserService) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(customUserService);
        provider.setPasswordEncoder(passwordEncoder()); // Use BCrypt
        return provider;


    }

    // THE SESSION EVENT PUBLISHER (The Counter)
    // Required to count how many sessions a user has active
    @Bean
    public HttpSessionEventPublisher httpSessionEventPublisher() {
        return new HttpSessionEventPublisher();
    }

    // THE AUTH MANAGER (Optional helper for future controllers)
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

}
