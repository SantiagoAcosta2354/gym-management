package com.gym.gymmanagement.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.gym.gymmanagement.entity.AppUser;
import com.gym.gymmanagement.repository.AppUserRepository;

@Controller
@RequestMapping("/users")
public class AppUserController {

    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public AppUserController(AppUserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("users", repository.findAll());
        return "users/list";
    }

    @GetMapping("/new")
    public String nuevo(Model model) {
        model.addAttribute("user", new AppUser());
        return "users/form";
    }

    @PostMapping("/save")
    public String guardar(@ModelAttribute("user") AppUser user,
                          @RequestParam(name = "newPassword", required = false) String newPassword,
                          RedirectAttributes redirectAttributes) {
        if (user.getId() != null) {
            AppUser current = repository.findById(user.getId()).orElseThrow();
            if (newPassword == null || newPassword.isBlank()) {
                user.setPassword(current.getPassword());
            } else {
                user.setPassword(passwordEncoder.encode(newPassword));
            }
        } else {
            if (newPassword == null || newPassword.isBlank()) {
                redirectAttributes.addFlashAttribute("error", "La contraseña es obligatoria para crear un usuario.");
                return "redirect:/users/new";
            }
            user.setPassword(passwordEncoder.encode(newPassword));
        }

        repository.save(user);
        redirectAttributes.addFlashAttribute("success", "Usuario guardado correctamente.");
        return "redirect:/users";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable Long id, Model model) {
        AppUser user = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + id));
        model.addAttribute("user", user);
        return "users/form";
    }

    @GetMapping("/delete/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        repository.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Usuario eliminado correctamente.");
        return "redirect:/users";
    }
}
