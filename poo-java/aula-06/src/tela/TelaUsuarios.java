package tela;

import modelo.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Aula 06 · Atividade em dupla: uma solução da tela de usuários, feita a partir da TelaTarefas.
 * Colunas como na tela "Usuários cadastrados" do enunciado do projeto.
 */
public class TelaUsuarios extends JFrame {
    private final List<Usuario> usuarios;
    private final DefaultTableModel dados = new DefaultTableModel(
            new Object[]{"Nome", "CPF", "E-mail", "Idade", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };
    private final JTable tabela = new JTable(dados);

    public TelaUsuarios(List<Usuario> usuarios) {
        super("Usuários cadastrados");
        this.usuarios = usuarios;

        JButton bloquear = new JButton("Bloquear");
        JButton ativar = new JButton("Ativar");
        bloquear.addActionListener(e -> {
            Usuario u = selecionado();
            if (u != null) {
                u.bloquear();
                atualizar();
            }
        });
        ativar.addActionListener(e -> {
            Usuario u = selecionado();
            if (u != null) {
                u.ativar();
                atualizar();
            }
        });

        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rodape.add(bloquear);
        rodape.add(ativar);

        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(rodape, BorderLayout.SOUTH);
        setSize(720, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        atualizar();
    }

    private void atualizar() {
        dados.setRowCount(0);
        for (Usuario u : usuarios) {
            dados.addRow(new Object[]{u.getNome(), u.getCpf(), u.getEmail(), u.getIdade(), u.getStatus()});
        }
    }

    private Usuario selecionado() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um usuário na tabela.");
            return null;
        }
        return usuarios.get(linha);
    }
}
