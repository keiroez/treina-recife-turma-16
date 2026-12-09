package dados;

import modelo.Prioridade;
import modelo.Projeto;
import modelo.RepositorioUsuarios;
import modelo.Tarefa;
import modelo.Usuario;

import java.time.LocalDate;
import java.util.List;

/**
 * Dados de exemplo, para as telas não começarem vazias.
 * Tudo fica na memória: ao fechar o programa, o que você cadastrou some.
 */
public class DadosExemplo {

    public static RepositorioUsuarios usuarios() {
        RepositorioUsuarios repositorio = new RepositorioUsuarios();
        repositorio.salvar(new Usuario("Lucas", "000.000.000-01", "lucas@sgp.com", "segredo1", LocalDate.of(1990, 5, 10)));
        repositorio.salvar(new Usuario("Daniel", "000.000.000-02", "daniel@sgp.com", "segredo2", LocalDate.of(1992, 3, 2)));
        return repositorio;
    }

    public static List<Projeto> projetos(RepositorioUsuarios usuarios) {
        Usuario lucas = usuarios.buscarPorCpf("000.000.000-01");
        Usuario daniel = usuarios.buscarPorCpf("000.000.000-02");

        Projeto formatura = new Projeto("Formatura da Treina", "Organizar a formatura da turma.", lucas);
        formatura.adicionarTarefa(new Tarefa("Definir local", "", Prioridade.ALTA, lucas));
        formatura.adicionarTarefa(new Tarefa("Contratar buffet", "", Prioridade.MEDIA, daniel));
        formatura.adicionarTarefa(new Tarefa("Enviar convites", "", Prioridade.BAIXA, lucas));

        Projeto site = new Projeto("Site da turma", "Página com fotos e contatos.", daniel);
        Tarefa layout = new Tarefa("Montar o layout", "", Prioridade.ALTA, daniel);
        site.adicionarTarefa(layout);
        site.adicionarTarefa(new Tarefa("Juntar as fotos", "", Prioridade.MEDIA, lucas));
        layout.iniciar();
        layout.concluir();

        return List.of(formatura, site);
    }
}
