package com.example.atividade2.service;

import com.example.atividade2.exception.EmailDuplicadoException;
import com.example.atividade2.exception.RecursoNaoEncontradoException;
import com.example.atividade2.model.FuncionarioModel;
import com.example.atividade2.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FuncionarioService {
    @Autowired
    private FuncionarioRepository repository;

    public List<FuncionarioModel> listarTodos() { return repository.findAll(); }
    public FuncionarioModel buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Funcionário não encontrado."));
    }

    public FuncionarioModel salvar(FuncionarioModel f) {
        if(repository.findByEmail(f.getEmail()).isPresent()) {
            throw new EmailDuplicadoException("Funcionário já cadastrado.");
        }
        return repository.save(f);
    }

    public FuncionarioModel atualizar(Long id, FuncionarioModel f) {
        FuncionarioModel existente = buscarPorId(id);
        if(!existente.getEmail().equals(f.getEmail()) && repository.findByEmail(f.getEmail()).isPresent()) {
            throw new EmailDuplicadoException("Email já em uso por outro funcionário.");
        }

        f.setId(id);
        return repository.save(f);
    }

    public void deletar(Long id) {
        FuncionarioModel existente = buscarPorId(id);
        repository.delete(existente);
    }
}