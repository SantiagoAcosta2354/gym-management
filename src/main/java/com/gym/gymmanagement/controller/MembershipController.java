package com.gym.gymmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.gym.gymmanagement.entity.Member;
import com.gym.gymmanagement.entity.Membership;
import com.gym.gymmanagement.entity.MembershipPlan;
import com.gym.gymmanagement.repository.MemberRepository;
import com.gym.gymmanagement.repository.MembershipPlanRepository;
import com.gym.gymmanagement.repository.MembershipRepository;

@Controller
@RequestMapping("/memberships")
public class MembershipController {

    private final MembershipRepository repository;
    private final MemberRepository memberRepository;
    private final MembershipPlanRepository planRepository;

    public MembershipController(MembershipRepository repository, MemberRepository memberRepository, MembershipPlanRepository planRepository) {
        this.repository = repository;
        this.memberRepository = memberRepository;
        this.planRepository = planRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("memberships", repository.findAll());
        return "memberships/list";
    }

    @GetMapping("/new")
    public String nuevo(Model model) {
        model.addAttribute("membership", new Membership());
        cargarListas(model);
        return "memberships/form";
    }

    @PostMapping("/save")
    public String guardar(Membership membership, @RequestParam Long memberId, @RequestParam Long planId) {
        Member member = memberRepository.findById(memberId).orElseThrow();
        MembershipPlan plan = planRepository.findById(planId).orElseThrow();
        membership.setMember(member);
        membership.setPlan(plan);
        repository.save(membership);
        return "redirect:/memberships";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Membership membership = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Membresía no encontrada: " + id));
        model.addAttribute("membership", membership);
        cargarListas(model);
        return "memberships/form";
    }

    @GetMapping("/delete/{id}")
    public String eliminar(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/memberships";
    }

    private void cargarListas(Model model) {
        model.addAttribute("members", memberRepository.findAll());
        model.addAttribute("plans", planRepository.findAll());
    }
}
