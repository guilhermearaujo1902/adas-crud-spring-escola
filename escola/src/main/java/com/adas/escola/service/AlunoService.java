package com.adas.escola.service;

import com.adas.escola.model.Aluno;
import com.adas.escola.repository.AlunoRepository;
import org.springframework.stereotype.Service;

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
}
