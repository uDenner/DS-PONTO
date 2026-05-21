package com.example.atividade2.dto;

import com.example.atividade2.model.FuncionarioModel;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class FuncionarioDTO {
    @NotBlank(message = "O nome é obrigatorio.")
    @Size(min = 2, message = "O nome deve conter no minimo 4 caracteres.")

    private String nome;

    @NotBlank(message = "O e-mail é obrigatorio.")
    @Email(message = "Deve ser um email valido.")
    private String email;

    @NotBlank(message = "A senha é obrigatorio.")
    @Size(min = 3,max = 8,message = "A senha deve ter de 3 a 8 digitos.")
    private String telefone;


    private String setor;
    private double salario;

    public FuncionarioDTO(FuncionarioModel f){
        this.nome = f.getNome();
        this.email = f.getEmail();
        this.telefone = f.getTelefone();
        this.setor = f.getSetor();
        this.salario = f.getSalario();
    }
}
