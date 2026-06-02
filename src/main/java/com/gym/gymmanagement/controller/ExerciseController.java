package com.gym.gymmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.gym.gymmanagement.entity.Exercise;
import com.gym.gymmanagement.repository.ExerciseRepository;

@Controller
@RequestMapping("/exercises")
public class ExerciseController {

    private final ExerciseRepository repository;

    public ExerciseController(ExerciseRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("exercises", repository.findAll());
        return "exercises/list";
    }

    @GetMapping("/new")
    public String nuevo(Model model) {
        model.addAttribute("exercise", new Exercise());
        return "exercises/form";
    }

    @PostMapping("/save")
    public String guardar(@ModelAttribute Exercise exercise) {
        repository.save(exercise);
        return "redirect:/exercises";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Exercise exercise = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Ejercicio no encontrado: " + id));
        model.addAttribute("exercise", exercise);
        return "exercises/form";
    }

    @GetMapping("/delete/{id}")
    public String eliminar(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/exercises";
    }
}
