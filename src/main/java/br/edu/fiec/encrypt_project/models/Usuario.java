package br.edu.fiec.encrypt_project.models;

import jakarta.persistence.Entity;

import java.util.UUID;


@Entity
public class Usuario {

    private UUID id;

    private String nome;

    private String CPF;

    private Integer idade;

    private String endereco;

    private String telefone;

    private String profissao;

    private String Email;

    private String senha;
}
