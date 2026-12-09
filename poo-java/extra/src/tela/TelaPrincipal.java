package tela;

import modelo.Projeto;
import modelo.RepositorioUsuarios;
import modelo.Usuario;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * A janela principal: menu à esquerda e, no centro, um painel por vez (CardLayout).
 */
public class TelaPrincipal extends JFrame {
    private final CardLayout cartas = new CardLayout();
    private final JPanel conteudo = new JPanel(cartas);

    public TelaPrincipal(Usuario logado, RepositorioUsuarios usuarios, List<Projeto> projetos, Runnable aoSair) {
        super("Gestão de Projetos · " + logado.getNome());

        PainelInicial inicio = new PainelInicial(projetos);
        PainelTarefas tarefas = new PainelTarefas(usuarios, projetos);
        conteudo.add(inicio, "inicio"); // cada painel é guardado com um nome
        conteudo.add(tarefas, "tarefas");

        JButton btInicio = new JButton("Início");
        JButton btTarefas = new JButton("Tarefas");
        JButton btSair = new JButton("Sair");
        btInicio.addActionListener(e -> {
            inicio.atualizar();
            cartas.show(conteudo, "inicio");
        });
        btTarefas.addActionListener(e -> {
            tarefas.atualizar();
            cartas.show(conteudo, "tarefas");
        });
        btSair.addActionListener(e -> {
            dispose();
            aoSair.run();
        });

        JPanel menu = new JPanel(new GridLayout(0, 1, 0, 8)); // 0 linhas = quantas precisar
        menu.add(btInicio);
        menu.add(btTarefas);
        menu.add(btSair);
        JPanel lateral = new JPanel(); // segura o menu no alto, sem esticar os botões
        lateral.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        lateral.add(menu);

        add(lateral, BorderLayout.WEST);
        add(conteudo, BorderLayout.CENTER);
        setSize(860, 440);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
