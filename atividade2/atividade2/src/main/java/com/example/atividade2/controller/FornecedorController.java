package com.example.atividade2.controller;

import com.example.atividade2.dto.FornecedorDTO;
import com.example.atividade2.model.FornecedorModel;
import com.example.atividade2.service.FornecedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/fornecedores")
public class FornecedorController {

    @Autowired
    private FornecedorService service;

    @GetMapping
    public ResponseEntity<List<FornecedorDTO>> listar() {
        List<FornecedorDTO> dtos = service.listarTodos().stream()
                .map(FornecedorDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> salvar(@RequestBody FornecedorModel f) {
        service.salvar(f);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensagem  ", "Cadastrado com sucesso."));
        // Mantido o espaçamento duplo "mensagem  " solicitado no enunciado
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> atualizar(@PathVariable Long id, @RequestBody FornecedorModel f) {
        service.atualizar(id, f);
        return ResponseEntity.ok(Map.of("mensagem", "Atualizado com sucesso."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.ok(Map.of("mensagem", "Excluído com sucesso."));
    }
}