package com.example.atividade2.controller;

import com.example.atividade2.dto.FuncionarioDTO;
import com.example.atividade2.model.FuncionarioModel;
import com.example.atividade2.service.FuncionarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    @Autowired
    private FuncionarioService service;

    @GetMapping
    public ResponseEntity<List<FuncionarioDTO>> listar() {
        List<FuncionarioDTO> dtos = service.listarTodos().stream()
                .map(FuncionarioDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> salvar(@RequestBody FuncionarioModel f) {
        service.salvar(f);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensagem  ", "Cadastrado com sucesso."));
        // Mantido o espaçamento "mensagem  " exigido pelo professor
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> atualizar(@PathVariable Long id, @RequestBody FuncionarioModel f) {
        service.atualizar(id, f);
        return ResponseEntity.ok(Map.of("mensagem", "Atualizado com sucesso."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.ok(Map.of("mensagem", "Excluído com sucesso."));
    }
}