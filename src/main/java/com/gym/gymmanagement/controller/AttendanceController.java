package com.gym.gymmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.gym.gymmanagement.entity.Attendance;
import com.gym.gymmanagement.entity.Member;
import com.gym.gymmanagement.repository.AttendanceRepository;
import com.gym.gymmanagement.repository.MemberRepository;

@Controller
@RequestMapping("/attendances")
public class AttendanceController {

    private final AttendanceRepository repository;
    private final MemberRepository memberRepository;

    public AttendanceController(AttendanceRepository repository, MemberRepository memberRepository) {
        this.repository = repository;
        this.memberRepository = memberRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("attendances", repository.findAll());
        return "attendances/list";
    }

    @GetMapping("/new")
    public String nuevo(Model model) {
        model.addAttribute("attendance", new Attendance());
        model.addAttribute("members", memberRepository.findAll());
        return "attendances/form";
    }

    @PostMapping("/save")
    public String guardar(Attendance attendance, @RequestParam Long memberId) {
        Member member = memberRepository.findById(memberId).orElseThrow();
        attendance.setMember(member);
        repository.save(attendance);
        return "redirect:/attendances";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Attendance attendance = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Asistencia no encontrada: " + id));
        model.addAttribute("attendance", attendance);
        model.addAttribute("members", memberRepository.findAll());
        return "attendances/form";
    }

    @GetMapping("/delete/{id}")
    public String eliminar(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/attendances";
    }
}
