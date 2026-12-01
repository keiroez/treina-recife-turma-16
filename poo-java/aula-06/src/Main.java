import modelo.Prioridade;
import modelo.Projeto;
import modelo.StatusTarefa;
import modelo.Tarefa;
import modelo.Usuario;

import java.time.LocalDate;

/**
 * Aula 06 · Modelagem do projeto. Versão de console (labs 1 e 2).
 * Para abrir as telas, rode o AppSwing.
 */
public class Main {
    public static void main(String[] args) {
        Usuario lucas = new Usuario("Lucas", "000.000.000-01", "lucas@sgp.com", "segredo1", LocalDate.of(1990, 5, 10));
        Projeto formatura = new Projeto("Formatura da Treina", "Organizar a formatura da turma.", lucas);

        // lab 1: tarefa com enums e regras de andamento
        Tarefa local = new Tarefa("Definir local", "Visitar três espaços.", Prioridade.ALTA, lucas);
        System.out.println(local);
        local.iniciar();
        System.out.println(local);
        local.concluir();
        System.out.println(local);
        Tarefa convites = new Tarefa("Enviar convites", "", Prioridade.BAIXA, lucas);
        try {
            convites.concluir();
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // lab 2: o projeto e as suas tarefas
        System.out.println("--- projeto ---");
        formatura.adicionarTarefa(local);
        formatura.adicionarTarefa(new Tarefa("Contratar buffet", "", Prioridade.MEDIA, lucas));
        formatura.adicionarTarefa(convites);
        System.out.println(formatura);
        System.out.println("Pendentes: " + formatura.tarefasPorStatus(StatusTarefa.PENDENTE));
        try {
            formatura.concluir();
        } catch (IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
