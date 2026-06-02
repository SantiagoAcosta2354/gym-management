package com.gym.gymmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.gym.gymmanagement.entity.Trainer;
import com.gym.gymmanagement.repository.TrainerRepository;

@Controller
@RequestMapping("/trainers")
public class TrainerController {

    private final TrainerRepository repository;

    public TrainerController(TrainerRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("trainers", repository.findAll());
        return "trainers/list";
    }

    @GetMapping("/new")
    public String nuevo(Model model) {
        model.addAttribute("trainer", new Trainer());
        return "trainers/form";
    }

    @PostMapping("/save")
    public String guardar(@ModelAttribute Trainer trainer) {
        repository.save(trainer);
        return "redirect:/trainers";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Trainer trainer = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Entrenador no encontrado: " + id));
        model.addAttribute("trainer", trainer);
        return "trainers/form";
    }

    @GetMapping("/delete/{id}")
    public String eliminar(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/trainers";
    }
}
