package com.example.atividade2.dto;


import com.example.atividade2.model.FornecedorModel;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class FornecedorDTO {

    @NotBlank(message = "O nome é obrigatorio.")
    @Size(min = 2, message = "O nome deve conter no minimo 4 caracteres.")
    private String nome;

    @NotBlank(message = "O e-mail é obrigatorio.")
    @Email(message = "Deve ser um email valido.")
    private String email;

    @NotBlank(message = "o telefone é obrigatorio.")
    @Size(min = 3,max = 8,message = "O numero de telefone deve ter de 11 digitos.")
    private String telefone;

    public FornecedorDTO(FornecedorModel f){
        this.nome = f.getNome();
        this.email = f.getEmail();
        this.telefone = f.getTelefone();

    }
}
