package com.gym.gymmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.gym.gymmanagement.entity.Member;
import com.gym.gymmanagement.repository.MemberRepository;

@Controller
@RequestMapping("/members")
public class MemberController {

    private final MemberRepository repository;

    public MemberController(MemberRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("members", repository.findAll());
        return "members/list";
    }

    @GetMapping("/new")
    public String nuevo(Model model) {
        model.addAttribute("member", new Member());
        return "members/form";
    }

    @PostMapping("/save")
    public String guardar(@ModelAttribute Member member) {
        repository.save(member);
        return "redirect:/members";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Member member = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Miembro no encontrado: " + id));
        model.addAttribute("member", member);
        return "members/form";
    }

    @GetMapping("/delete/{id}")
    public String eliminar(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/members";
    }
}
