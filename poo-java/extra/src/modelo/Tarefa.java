package modelo;

import java.time.LocalDate;

/**
 * A Tarefa com enums no lugar das Strings.
 * Uma tarefa TEM UM responsável (Usuario) e pertence a UM projeto.
 */
public class Tarefa {
    private String titulo;
    private String descricao;
    private LocalDate dataCriacao;
    private LocalDate dataConclusao;
    private Prioridade prioridade;
    private StatusTarefa status;
    private Usuario responsavel;
    private Projeto projeto; // preenchido pelo Projeto.adicionarTarefa

    public Tarefa(String titulo, String descricao, Prioridade prioridade, Usuario responsavel) {
        if (titulo == null || titulo.isBlank()) { // novo: o formulário conta com esta regra
            throw new IllegalArgumentException("o título é obrigatório");
        }
        this.titulo = titulo;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.responsavel = responsavel;
        this.status = StatusTarefa.PENDENTE;
        this.dataCriacao = LocalDate.now();
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public LocalDate getDataConclusao() {
        return dataConclusao;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public StatusTarefa getStatus() {
        return status;
    }

    public Usuario getResponsavel() {
        return responsavel;
    }

    public Projeto getProjeto() {
        return projeto;
    }

    // sem public: só classes do pacote modelo (o Projeto) chamam
    void vincularAo(Projeto projeto) {
        this.projeto = projeto;
    }

    public void iniciar() {
        if (status != StatusTarefa.PENDENTE) {
            throw new IllegalStateException("só dá para iniciar uma tarefa pendente (status atual: " + status + ")");
        }
        status = StatusTarefa.FAZENDO;
    }

    public void concluir() {
        if (status != StatusTarefa.FAZENDO) {
            throw new IllegalStateException("só dá para concluir uma tarefa em andamento (status atual: " + status + ")");
        }
        status = StatusTarefa.CONCLUIDA;
        dataConclusao = LocalDate.now();
    }

    // toString vem de Object, a superclasse de todas as classes: println(tarefa) usa este método
    @Override
    public String toString() {
        return titulo + " · " + prioridade + " · " + status;
    }
}
