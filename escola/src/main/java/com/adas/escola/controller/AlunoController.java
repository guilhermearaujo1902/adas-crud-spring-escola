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
    public ResponseEntity<Aluno> insert(@RequestBody Aluno aluno) {
        return ResponseEntity.status(201).body(this.alunoService.save(aluno, null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aluno> update(@RequestBody Aluno aluno, @PathVariable Integer id) {
        return ResponseEntity.ok().body(this.alunoService.save(aluno, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Aluno> delete(@PathVariable Integer id) {
        return ResponseEntity.ok().body(this.alunoService.delete(id));
    }

    /*
    * Exercício
    * - criar um endpoint para receber 4 notas de um aluno específico
    * - atualizar a média desse aluno
    * - validar e atualizar o status do aluno com base em sua média, sendo >= 7 o aluno está aprovado
    * */

}
