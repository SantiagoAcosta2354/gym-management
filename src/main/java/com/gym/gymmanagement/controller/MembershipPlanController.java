package com.gym.gymmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.gym.gymmanagement.entity.MembershipPlan;
import com.gym.gymmanagement.repository.MembershipPlanRepository;

@Controller
@RequestMapping("/plans")
public class MembershipPlanController {

    private final MembershipPlanRepository repository;

    public MembershipPlanController(MembershipPlanRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("plans", repository.findAll());
        return "plans/list";
    }

    @GetMapping("/new")
    public String nuevo(Model model) {
        model.addAttribute("plan", new MembershipPlan());
        return "plans/form";
    }

    @PostMapping("/save")
    public String guardar(@ModelAttribute MembershipPlan plan) {
        repository.save(plan);
        return "redirect:/plans";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable Long id, Model model) {
        MembershipPlan plan = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Plan no encontrado: " + id));
        model.addAttribute("plan", plan);
        return "plans/form";
    }

    @GetMapping("/delete/{id}")
    public String eliminar(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/plans";
    }
}
