import modelo.Prioridade;
import modelo.Projeto;
import modelo.Tarefa;
import modelo.Usuario;
import tela.TelaTarefas;
import tela.TelaUsuarios;

import javax.swing.SwingUtilities;
import java.time.LocalDate;
import java.util.List;

/**
 * Aula 06 · Abre as duas telas com dados de exemplo.
 */
public class AppSwing {
    public static void main(String[] args) {
        Usuario lucas = new Usuario("Lucas", "000.000.000-01", "lucas@sgp.com", "segredo1", LocalDate.of(1990, 5, 10));
        Usuario daniel = new Usuario("Daniel", "000.000.000-02", "daniel@sgp.com", "segredo2", LocalDate.of(1992, 3, 2));
        Projeto formatura = new Projeto("Formatura da Treina", "Organizar a formatura da turma.", lucas);
        formatura.adicionarTarefa(new Tarefa("Definir local", "", Prioridade.ALTA, lucas));
        formatura.adicionarTarefa(new Tarefa("Contratar buffet", "", Prioridade.MEDIA, daniel));
        formatura.adicionarTarefa(new Tarefa("Enviar convites", "", Prioridade.BAIXA, lucas));

        // janelas Swing devem ser criadas pela "thread da interface"
        SwingUtilities.invokeLater(() -> {
            new TelaTarefas(formatura).setVisible(true);
            new TelaUsuarios(List.of(lucas, daniel)).setVisible(true);
        });
    }
}
