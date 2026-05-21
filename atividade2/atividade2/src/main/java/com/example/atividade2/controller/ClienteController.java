package com.example.atividade2.controller;

import com.example.atividade2.dto.ClienteDTO;
import com.example.atividade2.model.ClienteModel;
import com.example.atividade2.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService service;

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> listar() {
        List<ClienteDTO> dtos = service.listarTodos().stream()
                .map(ClienteDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> salvar(@RequestBody ClienteModel c) {
        service.salvar(c);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensagem  ", "Cadastrado com sucesso."));
        // Mantido o espaçamento duplo "mensagem  " solicitado no enunciado
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> atualizar(@PathVariable Long id, @RequestBody ClienteModel c) {
        service.atualizar(id, c);
        return ResponseEntity.ok(Map.of("mensagem", "Atualizado com sucesso."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.ok(Map.of("mensagem", "Excluído com sucesso."));
    }
}