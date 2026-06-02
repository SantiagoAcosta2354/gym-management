package com.gym.gymmanagement.service;

import java.util.Locale;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.gym.gymmanagement.entity.AppUser;
import com.gym.gymmanagement.repository.AppUserRepository;

@Service
public class DatabaseUserDetailsService implements UserDetailsService {

    private final AppUserRepository appUserRepository;

    public DatabaseUserDetailsService(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser appUser = appUserRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        String estado = appUser.getEstado() == null ? "Activo" : appUser.getEstado();
        boolean enabled = estado.equalsIgnoreCase("Activo");

        String role = normalizeRole(appUser.getRol());
        String password = normalizePassword(appUser.getPassword());

        return User.withUsername(appUser.getUsername())
                .password(password)
                .roles(role)
                .disabled(!enabled)
                .build();
    }

    private String normalizeRole(String rol) {
        if (rol == null || rol.isBlank()) {
            return "ENCARGADO";
        }
        return rol.replace("ROLE_", "").trim().toUpperCase(Locale.ROOT);
    }

    private String normalizePassword(String password) {
        if (password == null || password.isBlank()) {
            return "{noop}";
        }

        // Permite usar contraseñas antiguas en texto plano del script inicial.
        // Para nuevos usuarios, el sistema guarda la contraseña con BCrypt.
        if (password.startsWith("{")) {
            return password;
        }

        if (password.startsWith("$2a$") || password.startsWith("$2b$") || password.startsWith("$2y$")) {
            return "{bcrypt}" + password;
        }

        return "{noop}" + password;
    }
}
