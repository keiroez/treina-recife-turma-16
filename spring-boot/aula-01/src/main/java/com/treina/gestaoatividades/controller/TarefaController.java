package com.treina.gestaoatividades.controller;

import com.treina.gestaoatividades.modelo.Prioridade;
import com.treina.gestaoatividades.modelo.Tarefa;
import com.treina.gestaoatividades.modelo.Usuario;
import java.time.LocalDate;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Aula 01 · Lab: GET /tarefas devolve as tarefas da "Formatura da Treina" em JSON.
 * As tarefas são criadas com new Tarefa(...), sem passar pelo projeto: a ligação
 * tarefa-projeto no JSON é assunto da aula 06 (relacionamentos).
 */
@RestController
public class TarefaController {

    @GetMapping("/tarefas")
    public List<Tarefa> listar() {
        return criarTarefas();
    }

    // Bônus do lab: quantas tarefas existem
    @GetMapping("/tarefas/total")
    public int total() {
        return criarTarefas().size();
    }

    private List<Tarefa> criarTarefas() {
        Usuario lucas = new Usuario("Lucas", "000.000.000-01", "lucas@sgp.com", "Senha@123", LocalDate.of(1990, 5, 10));
        Tarefa local = new Tarefa("Definir local", "Salão ou clube", Prioridade.ALTA, lucas);
        Tarefa buffet = new Tarefa("Contratar buffet", "Pedir três orçamentos", Prioridade.MEDIA, lucas);
        Tarefa convites = new Tarefa("Enviar convites", "", Prioridade.BAIXA, lucas);
        local.iniciar();
        return List.of(local, buffet, convites);
    }
}
