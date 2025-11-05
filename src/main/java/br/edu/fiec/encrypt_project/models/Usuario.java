package br.edu.fiec.encrypt_project.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id", updatable = false, nullable = false)
    private Integer id;

    @Column(name="nome")
    private String nome;

    @Column(name="CPF")
    private String cpf;

    @Column(name="idade")
    private Integer idade;

    @Column(name="endereco")
    private String endereco;

    @Column(name="telefone")
    private String telefone;

    @Column(name="profissao")
    private String profissao;

    @Column(name="email")
    private String email;

    @Column(name="senha", length = 512)
    private String senha;


    public Usuario(String nome, String cpf, Integer idade, String endereco, String telefone, String profissao, String email, String senha) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.endereco = endereco;
        this.telefone = telefone;
        this.profissao = profissao;
        this.email = email;
        this.senha = senha;
    }
}
