package com.gym.gymmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/access-denied", "/css/**", "/js/**", "/images/**", "/error").permitAll()

                // Solo administrador
                .requestMatchers("/users/**", "/trainers/**").hasRole("ADMIN")
                .requestMatchers("/plans/new", "/plans/save", "/plans/edit/**", "/plans/delete/**").hasRole("ADMIN")
                .requestMatchers("/members/delete/**").hasRole("ADMIN")

                // Administrador y encargado/recepción
                .requestMatchers("/members/new", "/members/save", "/members/edit/**").hasAnyRole("ADMIN", "ENCARGADO", "RECEPCION")
                .requestMatchers("/memberships/**", "/payments/**").hasAnyRole("ADMIN", "ENCARGADO", "RECEPCION")
                .requestMatchers("/attendances/new", "/attendances/save", "/attendances/edit/**", "/attendances/delete/**").hasAnyRole("ADMIN", "ENCARGADO", "RECEPCION")

                // Lecturas compartidas
                .requestMatchers("/members", "/attendances").hasAnyRole("ADMIN", "ENCARGADO", "RECEPCION", "ENTRENADOR")
                .requestMatchers("/plans").hasAnyRole("ADMIN", "ENCARGADO", "RECEPCION")

                // Módulos deportivos
                .requestMatchers("/exercises/**", "/routines/**", "/routine-exercises/**").hasAnyRole("ADMIN", "ENTRENADOR")

                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/", true)
                .failureUrl("/login?error=true")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout=true")
                .permitAll()
            )
            .exceptionHandling(exception -> exception
                .accessDeniedPage("/access-denied")
            );

        return http.build();
    }
}
