import dados.DadosExemplo;
import modelo.Projeto;
import modelo.RepositorioUsuarios;
import tela.TelaLogin;
import tela.TelaPrincipal;

import javax.swing.SwingUtilities;
import java.util.List;

/**
 * Ponto de partida: cria os dados e abre o login.
 * Entre com lucas@sgp.com e a senha segredo1.
 */
public class App {
    public static void main(String[] args) {
        RepositorioUsuarios usuarios = DadosExemplo.usuarios();
        List<Projeto> projetos = DadosExemplo.projetos(usuarios);
        SwingUtilities.invokeLater(() -> abrirLogin(usuarios, projetos));
    }

    private static void abrirLogin(RepositorioUsuarios usuarios, List<Projeto> projetos) {
        new TelaLogin(usuarios, logado -> {
            Runnable aoSair = () -> abrirLogin(usuarios, projetos); // "Sair" volta para cá
            new TelaPrincipal(logado, usuarios, projetos, aoSair).setVisible(true);
        }).setVisible(true);
    }
}
