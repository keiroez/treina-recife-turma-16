package com.treina.gestaoatividades.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Aula 06 · Lab 2: o Projeto TEM UM responsável e TEM VÁRIAS tarefas.
 * No banco (módulo de SQL), é a chave estrangeira idprojetos na tabela tarefas.
 */
public class Projeto {
    private String nome;
    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dataConclusao;
    private StatusProjeto status;
    private Usuario responsavel;
    private List<Tarefa> tarefas = new ArrayList<>();

    public Projeto(String nome, String descricao, Usuario responsavel) {
        this.nome = nome;
        this.descricao = descricao;
        this.responsavel = responsavel;
        this.status = StatusProjeto.ATIVO;
        this.dataInicio = LocalDate.now();
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataConclusao() {
        return dataConclusao;
    }

    public StatusProjeto getStatus() {
        return status;
    }

    public Usuario getResponsavel() {
        return responsavel;
    }

    // devolve uma cópia que não pode ser alterada: tarefa só entra pelo adicionarTarefa
    public List<Tarefa> getTarefas() {
        return List.copyOf(tarefas);
    }

    public void adicionarTarefa(Tarefa tarefa) {
        if (status != StatusProjeto.ATIVO) {
            throw new IllegalStateException("o projeto não está ativo");
        }
        tarefas.add(tarefa);
        tarefa.vincularAo(this);
    }

    // Exercício 1 · só remove tarefa que ainda não começou
    public void removerTarefa(Tarefa tarefa) {
        if (tarefa.getStatus() != StatusTarefa.PENDENTE) {
            throw new IllegalStateException("só dá para remover tarefa pendente");
        }
        tarefas.remove(tarefa);
    }

    // Exercício 1 · cancelar só a partir de ATIVO
    public void cancelar() {
        if (status != StatusProjeto.ATIVO) {
            throw new IllegalStateException("só dá para cancelar um projeto ativo");
        }
        status = StatusProjeto.CANCELADO;
    }

    public List<Tarefa> tarefasPorStatus(StatusTarefa status) {
        List<Tarefa> lista = new ArrayList<>();
        for (Tarefa t : tarefas) {
            if (t.getStatus() == status) {
                lista.add(t);
            }
        }
        return lista;
    }

    public int percentualConcluido() {
        if (tarefas.isEmpty()) {
            return 0;
        }
        return tarefasPorStatus(StatusTarefa.CONCLUIDA).size() * 100 / tarefas.size();
    }

    public void concluir() {
        int abertas = tarefas.size() - tarefasPorStatus(StatusTarefa.CONCLUIDA).size();
        if (abertas > 0) {
            throw new IllegalStateException("o projeto ainda tem " + abertas + " tarefa(s) aberta(s)");
        }
        status = StatusProjeto.CONCLUIDO;
        dataConclusao = LocalDate.now();
    }

    @Override
    public String toString() {
        return nome + " · " + tarefas.size() + " tarefas · " + percentualConcluido() + "% concluído";
    }
}
