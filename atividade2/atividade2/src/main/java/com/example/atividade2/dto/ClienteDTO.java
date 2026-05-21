package com.example.atividade2.dto;

import com.example.atividade2.model.ClienteModel;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ClienteDTO {

    @NotBlank(message = "O nome é obrigatorio.")
    @Size(min = 2, message = "O nome deve conter no minimo 4 caracteres.")
    private String nome;


    private String datadenasscimento;

    @NotBlank(message = "O e-mail é obrigatorio.")
    @Email(message = "Deve ser um email valido.")
    private String email;

    public ClienteDTO(ClienteModel c){
        this.nome = c.getNome();
        this.datadenasscimento = c.getDatadenascimento();
        this.email = c.getEmail();
    }
}
