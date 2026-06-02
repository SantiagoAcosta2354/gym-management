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
import com.gym.gymmanagement.entity.Payment;
import com.gym.gymmanagement.repository.MemberRepository;
import com.gym.gymmanagement.repository.MembershipRepository;
import com.gym.gymmanagement.repository.PaymentRepository;

@Controller
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentRepository repository;
    private final MemberRepository memberRepository;
    private final MembershipRepository membershipRepository;

    public PaymentController(PaymentRepository repository, MemberRepository memberRepository, MembershipRepository membershipRepository) {
        this.repository = repository;
        this.memberRepository = memberRepository;
        this.membershipRepository = membershipRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("payments", repository.findAll());
        return "payments/list";
    }

    @GetMapping("/new")
    public String nuevo(Model model) {
        model.addAttribute("payment", new Payment());
        cargarListas(model);
        return "payments/form";
    }

    @PostMapping("/save")
    public String guardar(Payment payment, @RequestParam Long memberId, @RequestParam(required = false) Long membershipId) {
        Member member = memberRepository.findById(memberId).orElseThrow();
        payment.setMember(member);
        if (membershipId != null) {
            Membership membership = membershipRepository.findById(membershipId).orElse(null);
            payment.setMembership(membership);
        }
        repository.save(payment);
        return "redirect:/payments";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Payment payment = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Pago no encontrado: " + id));
        model.addAttribute("payment", payment);
        cargarListas(model);
        return "payments/form";
    }

    @GetMapping("/delete/{id}")
    public String eliminar(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/payments";
    }

    private void cargarListas(Model model) {
        model.addAttribute("members", memberRepository.findAll());
        model.addAttribute("memberships", membershipRepository.findAll());
    }
}
