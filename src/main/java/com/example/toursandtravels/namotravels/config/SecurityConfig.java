package com.example.toursandtravels.namotravels.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/", "/index", "/login", "/signup", "/usersignup",
                    "/packages", "/hotels", "/trains", "/flights",
                    "/css/**", "/js/**", "/images/**", "/videos/**"
                ).permitAll()
                
                .requestMatchers(
                    "/booking", "/create-booking", "/my-account", 
                    "/flights/booking", "/trains/booking", 
                    "/my-account/bookings/delete/**"
                ).authenticated()

                .requestMatchers("/admin/**").hasRole("ADMIN") 
                
                .anyRequest().authenticated() 
            )
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/userlogin")
                .usernameParameter("email")
                .defaultSuccessUrl("/index", true)
                .failureUrl("/login?error=true")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout=true")
                .permitAll()
            )
            .csrf(csrf -> csrf.disable());
        return http.build();
    }
}