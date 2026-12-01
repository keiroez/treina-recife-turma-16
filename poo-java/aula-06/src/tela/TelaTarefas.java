package tela;

import modelo.Projeto;
import modelo.Tarefa;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Aula 06 · A tela de tarefas, em Swing (a biblioteca de janelas que já vem com o Java).
 * A tela só MOSTRA e CHAMA métodos: as regras continuam nas classes do pacote modelo.
 * Ela é o modelo para a atividade em dupla (TelaUsuarios).
 */
public class TelaTarefas extends JFrame {
    private final Projeto projeto;
    private final DefaultTableModel dados = new DefaultTableModel(
            new Object[]{"Título", "Prioridade", "Status", "Responsável"}, 0) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false; // a tabela só mostra; quem muda são os botões
        }
    };
    private final JTable tabela = new JTable(dados);
    private final JLabel progresso = new JLabel();

    public TelaTarefas(Projeto projeto) {
        super("Tarefas · " + projeto.getNome());
        this.projeto = projeto;

        JButton iniciar = new JButton("Iniciar");
        JButton concluir = new JButton("Concluir");
        // "quando clicar, faça": e -> ... é uma ação curta escrita na hora (lambda)
        iniciar.addActionListener(e -> iniciarSelecionada());
        concluir.addActionListener(e -> concluirSelecionada());

        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rodape.add(iniciar);
        rodape.add(concluir);
        rodape.add(progresso);

        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(rodape, BorderLayout.SOUTH);
        setSize(640, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        atualizar();
    }

    private void atualizar() {
        dados.setRowCount(0);
        for (Tarefa t : projeto.getTarefas()) {
            dados.addRow(new Object[]{t.getTitulo(), t.getPrioridade(), t.getStatus(), t.getResponsavel().getNome()});
        }
        progresso.setText("Concluído: " + projeto.percentualConcluido() + "%");
    }

    private Tarefa selecionada() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma tarefa na tabela.");
            return null;
        }
        return projeto.getTarefas().get(linha);
    }

    private void iniciarSelecionada() {
        Tarefa t = selecionada();
        if (t == null) {
            return;
        }
        try {
            t.iniciar();
            atualizar();
        } catch (IllegalStateException ex) {
            avisar(ex.getMessage());
        }
    }

    private void concluirSelecionada() {
        Tarefa t = selecionada();
        if (t == null) {
            return;
        }
        try {
            t.concluir();
            atualizar();
        } catch (IllegalStateException ex) {
            avisar(ex.getMessage());
        }
    }

    private void avisar(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Não foi possível", JOptionPane.WARNING_MESSAGE);
    }
}
