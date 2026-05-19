package com.gym.gymmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.gym.gymmanagement.entity.Member;
import com.gym.gymmanagement.repository.MemberRepository;

@RestController
@RequestMapping("/members")
public class MemberController {

    @Autowired
    private MemberRepository repository;

    // LISTAR TODOS
    @GetMapping
    public List<Member> listar() {
        return repository.findAll();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Member buscarPorId(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // GUARDAR
    @PostMapping
    public Member guardar(@RequestBody Member member) {
        return repository.save(member);
    }
    
 // ACTUALIZAR
    @PutMapping("/{id}")
    public Member actualizar(@PathVariable Long id, @RequestBody Member memberActualizado) {

        Member member = repository.findById(id).orElse(null);

        if (member == null) {
            return null;
        }

        member.setNombre(memberActualizado.getNombre());

        return repository.save(member);
    }
    
 // ELIMINAR
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {

        repository.deleteById(id);

        return "Miembro eliminado correctamente";
    }
}