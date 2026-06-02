package com.gym.gymmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.gym.gymmanagement.entity.Member;
import com.gym.gymmanagement.entity.Trainer;
import com.gym.gymmanagement.entity.WorkoutRoutine;
import com.gym.gymmanagement.repository.MemberRepository;
import com.gym.gymmanagement.repository.TrainerRepository;
import com.gym.gymmanagement.repository.WorkoutRoutineRepository;

@Controller
@RequestMapping("/routines")
public class WorkoutRoutineController {

    private final WorkoutRoutineRepository repository;
    private final MemberRepository memberRepository;
    private final TrainerRepository trainerRepository;

    public WorkoutRoutineController(WorkoutRoutineRepository repository, MemberRepository memberRepository, TrainerRepository trainerRepository) {
        this.repository = repository;
        this.memberRepository = memberRepository;
        this.trainerRepository = trainerRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("routines", repository.findAll());
        return "routines/list";
    }

    @GetMapping("/new")
    public String nuevo(Model model) {
        model.addAttribute("routine", new WorkoutRoutine());
        cargarListas(model);
        return "routines/form";
    }

    @PostMapping("/save")
    public String guardar(WorkoutRoutine routine, @RequestParam Long memberId, @RequestParam(required = false) Long trainerId) {
        Member member = memberRepository.findById(memberId).orElseThrow();
        routine.setMember(member);
        if (trainerId != null) {
            Trainer trainer = trainerRepository.findById(trainerId).orElse(null);
            routine.setTrainer(trainer);
        }
        repository.save(routine);
        return "redirect:/routines";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable Long id, Model model) {
        WorkoutRoutine routine = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Rutina no encontrada: " + id));
        model.addAttribute("routine", routine);
        cargarListas(model);
        return "routines/form";
    }

    @GetMapping("/delete/{id}")
    public String eliminar(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/routines";
    }

    private void cargarListas(Model model) {
        model.addAttribute("members", memberRepository.findAll());
        model.addAttribute("trainers", trainerRepository.findAll());
    }
}
