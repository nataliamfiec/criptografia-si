package br.edu.fiec.encrypt_project.models.Dtos;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {

    private String nome;
    private String cpf;
    private Integer idade;
    private String endereco;
    private String telefone;
    private String profissao;
    private String email;
    private String senha;
}
