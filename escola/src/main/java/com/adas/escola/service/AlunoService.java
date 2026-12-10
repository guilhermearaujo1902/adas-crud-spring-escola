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

    public Aluno save(Integer id, String name, boolean status, Integer age, Double average) {
        if (name.isEmpty() || name.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Faltou enviar valor para o parametro 'name'");
        }

        Aluno aluno;

        if (id == null) {
            // Seguindo a rotina do IF, o banco executa o comando INSERT
            // Declaração de objeto com construtor do Lombok
            aluno = Aluno.builder()
                    .name(name)
                    .status(status)
                    .age(age)
                    .average(average)
                    .build();
            return this.alunoRepository.save(aluno);
        } else {
            // Seguindo a rotina do ELSE, o banco executa o comando UPDATE
            aluno = this.findById(id);
            aluno.setName(name);
            aluno.setStatus(status);
            aluno.setAge(age);
            aluno.setAverage(average);
            return this.alunoRepository.save(aluno);
        }
    }

    public Aluno delete(Integer id) {
        Aluno alunoExclusao = this.findById(id);
        this.alunoRepository.delete(alunoExclusao);
        return alunoExclusao;
    }

}
