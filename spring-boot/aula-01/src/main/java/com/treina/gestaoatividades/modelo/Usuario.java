package com.treina.gestaoatividades.modelo;

import java.time.LocalDate;
import java.time.Period;

/**
 * Aula 06 · O Usuario do projeto, como no diagrama do enunciado (sem o id, que virá do banco no Spring).
 * Junta o que vimos: encapsulamento (aula 02), exceções (aula 05) e agora enum e LocalDate.
 */
public class Usuario {
    private String nome;
    private String cpf;
    private String email;
    private String senha;
    private LocalDate dataNascimento;
    private StatusUsuario status;

    public Usuario(String nome, String cpf, String email, String senha, LocalDate dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        setEmail(email);
        this.senha = senha;
        this.dataNascimento = dataNascimento;
        this.status = StatusUsuario.ATIVO;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public StatusUsuario getStatus() {
        return status;
    }

    // a tela de usuários do enunciado mostra a idade: ela é calculada, não guardada
    public int getIdade() {
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("e-mail inválido: " + email);
        }
        this.email = email;
    }

    public boolean verificarSenha(String tentativa) {
        return senha.equals(tentativa);
    }

    public void bloquear() {
        status = StatusUsuario.BLOQUEADO;
    }

    public void ativar() {
        status = StatusUsuario.ATIVO;
    }

    @Override
    public String toString() {
        return nome + " (" + status + ")";
    }
}
