package com.adas.escola.controller;

import com.adas.escola.model.Aluno;
import com.adas.escola.service.AlunoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @GetMapping
    public ResponseEntity<List<Aluno>> findAll() {
        return ResponseEntity.ok().body(this.alunoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aluno> findById(@PathVariable Integer id) {
        return ResponseEntity.ok().body(this.alunoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Aluno> insert(
            @RequestParam String name,
            @RequestParam Integer age
    ) {
        return ResponseEntity.status(201).body(this.alunoService.save(null, name, true, age, null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aluno> update(
            @PathVariable Integer id,
            @RequestParam String name,
            @RequestParam Integer age
    ) {
        return ResponseEntity.ok().body(this.alunoService.save(id, name, true, age, null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Aluno> delete(@PathVariable Integer id) {
        return ResponseEntity.ok().body(this.alunoService.delete(id));
    }

}
