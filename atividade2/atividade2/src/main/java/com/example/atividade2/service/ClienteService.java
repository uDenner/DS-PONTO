package com.example.atividade2.service;

import com.example.atividade2.exception.EmailDuplicadoException;
import com.example.atividade2.exception.RecursoNaoEncontradoException;
import com.example.atividade2.model.ClienteModel;
import com.example.atividade2.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository repository;

    public List<ClienteModel> listarTodos() {
        return repository.findAll();
    }

    public ClienteModel buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado."));
    }

    public ClienteModel salvar(ClienteModel c) {
        if(repository.findByEmail(c.getEmail()).isPresent()) {
            throw new EmailDuplicadoException("Cliente já cadastrado com este e-mail.");
        }
        return repository.save(c);
    }

    public ClienteModel atualizar(Long id, ClienteModel c) {
        ClienteModel existente = buscarPorId(id);
        if(!existente.getEmail().equals(c.getEmail()) && repository.findByEmail(c.getEmail()).isPresent()) {
            throw new EmailDuplicadoException("Email já em uso por outro cliente.");
        }
        c.setId(id);
        return repository.save(c);
    }

    public void deletar(Long id) {
        ClienteModel existente = buscarPorId(id);
        repository.delete(existente);
    }
}