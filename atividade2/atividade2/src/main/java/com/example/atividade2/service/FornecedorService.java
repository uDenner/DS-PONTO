package com.example.atividade2.service;

import com.example.atividade2.exception.EmailDuplicadoException;
import com.example.atividade2.exception.RecursoNaoEncontradoException;
import com.example.atividade2.model.FornecedorModel;
import com.example.atividade2.repository.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FornecedorService {
    @Autowired
    private FornecedorRepository repository;

    public List<FornecedorModel> listarTodos() {
        return repository.findAll();
    }

    public FornecedorModel buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Fornecedor não encontrado."));
    }

    public FornecedorModel salvar(FornecedorModel f) {
        if(repository.findByEmail(f.getEmail()).isPresent()) {
            throw new EmailDuplicadoException("Fornecedor já cadastrado com este e-mail.");
        }
        return repository.save(f);
    }

    public FornecedorModel atualizar(Long id, FornecedorModel f) {
        FornecedorModel existente = buscarPorId(id);
        if(!existente.getEmail().equals(f.getEmail()) && repository.findByEmail(f.getEmail()).isPresent()) {
            throw new EmailDuplicadoException("Email já em uso por outro fornecedor.");
        }
        f.setId(id);
        return repository.save(f);
    }

    public void deletar(Long id) {
        FornecedorModel existente = buscarPorId(id);
        repository.delete(existente);
    }
}