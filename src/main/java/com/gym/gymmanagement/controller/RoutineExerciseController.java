package com.gym.gymmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.gym.gymmanagement.entity.Exercise;
import com.gym.gymmanagement.entity.RoutineExercise;
import com.gym.gymmanagement.entity.WorkoutRoutine;
import com.gym.gymmanagement.repository.ExerciseRepository;
import com.gym.gymmanagement.repository.RoutineExerciseRepository;
import com.gym.gymmanagement.repository.WorkoutRoutineRepository;

@Controller
@RequestMapping("/routine-exercises")
public class RoutineExerciseController {

    private final RoutineExerciseRepository repository;
    private final WorkoutRoutineRepository routineRepository;
    private final ExerciseRepository exerciseRepository;

    public RoutineExerciseController(RoutineExerciseRepository repository, WorkoutRoutineRepository routineRepository, ExerciseRepository exerciseRepository) {
        this.repository = repository;
        this.routineRepository = routineRepository;
        this.exerciseRepository = exerciseRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("routineExercises", repository.findAll());
        return "routine-exercises/list";
    }

    @GetMapping("/new")
    public String nuevo(Model model) {
        model.addAttribute("routineExercise", new RoutineExercise());
        cargarListas(model);
        return "routine-exercises/form";
    }

    @PostMapping("/save")
    public String guardar(RoutineExercise routineExercise, @RequestParam Long routineId, @RequestParam Long exerciseId) {
        WorkoutRoutine routine = routineRepository.findById(routineId).orElseThrow();
        Exercise exercise = exerciseRepository.findById(exerciseId).orElseThrow();
        routineExercise.setRoutine(routine);
        routineExercise.setExercise(exercise);
        repository.save(routineExercise);
        return "redirect:/routine-exercises";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable Long id, Model model) {
        RoutineExercise routineExercise = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Ejercicio de rutina no encontrado: " + id));
        model.addAttribute("routineExercise", routineExercise);
        cargarListas(model);
        return "routine-exercises/form";
    }

    @GetMapping("/delete/{id}")
    public String eliminar(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/routine-exercises";
    }

    private void cargarListas(Model model) {
        model.addAttribute("routines", routineRepository.findAll());
        model.addAttribute("exercises", exerciseRepository.findAll());
    }
}
