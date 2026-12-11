package com.adas.escola.service;

import com.adas.escola.model.Aluno;
import com.adas.escola.repository.AlunoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository){
        this.alunoRepository = alunoRepository;
    }

    public List<Aluno> findAll() {
        return this.alunoRepository.findAll();
    }

    public Aluno findById(Integer id) {
        Aluno alunoFiltrado = this.alunoRepository.findById(id).orElse(null);
        if (alunoFiltrado == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Aluno não encontrado com o id " + id);
        }
        return alunoFiltrado;
    }

    public Aluno save(Aluno aluno, Integer id) {
        if (aluno.getName().isEmpty() || aluno.getName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Faltou enviar valor para o parametro 'name'");
        }

        Aluno alunoValidar = this.findById(id);

        return this.alunoRepository.save(aluno);
    }

    public Aluno delete(Integer id) {
        Aluno alunoExclusao = this.findById(id);
        this.alunoRepository.delete(alunoExclusao);
        return alunoExclusao;
    }

}
