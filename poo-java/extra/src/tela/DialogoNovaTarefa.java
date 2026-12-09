package tela;

import modelo.Prioridade;
import modelo.Projeto;
import modelo.Tarefa;
import modelo.Usuario;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * O formulário de nova tarefa, numa janelinha (JDialog) por cima da principal.
 */
public class DialogoNovaTarefa extends JDialog {
    private final List<Projeto> projetos;
    private final List<Usuario> responsaveis;
    private final JTextField titulo = new JTextField(24);
    private final JTextField descricao = new JTextField(24);
    private final JComboBox<Prioridade> prioridade = new JComboBox<>(Prioridade.values());
    private final JComboBox<String> projeto = new JComboBox<>();
    private final JComboBox<String> responsavel = new JComboBox<>();

    public DialogoNovaTarefa(Window dona, List<Projeto> projetos, List<Usuario> responsaveis) {
        super(dona, "Nova tarefa", ModalityType.APPLICATION_MODAL); // modal: trava a janela de trás
        this.projetos = projetos;
        this.responsaveis = responsaveis;

        // as listas mostram nomes; a posição escolhida diz qual é o objeto
        for (Projeto p : projetos) {
            projeto.addItem(p.getNome());
        }
        for (Usuario u : responsaveis) {
            responsavel.addItem(u.getNome());
        }
        prioridade.setSelectedItem(Prioridade.MEDIA);

        JPanel campos = new JPanel(new GridLayout(0, 2, 8, 8)); // duas colunas: rótulo e campo
        campos.setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));
        campos.add(new JLabel("Título"));
        campos.add(titulo);
        campos.add(new JLabel("Descrição"));
        campos.add(descricao);
        campos.add(new JLabel("Prioridade"));
        campos.add(prioridade);
        campos.add(new JLabel("Projeto"));
        campos.add(projeto);
        campos.add(new JLabel("Responsável"));
        campos.add(responsavel);

        JButton salvar = new JButton("Salvar");
        JButton cancelar = new JButton("Cancelar");
        salvar.addActionListener(e -> salvar());
        cancelar.addActionListener(e -> dispose());

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoes.add(cancelar);
        botoes.add(salvar);

        add(campos, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(salvar);
        pack();
        setLocationRelativeTo(dona);
    }

    private void salvar() {
        try {
            Usuario dono = responsaveis.get(responsavel.getSelectedIndex());
            Tarefa tarefa = new Tarefa(titulo.getText().trim(), descricao.getText().trim(),
                    (Prioridade) prioridade.getSelectedItem(), dono);
            projetos.get(projeto.getSelectedIndex()).adicionarTarefa(tarefa);
            dispose(); // só fecha se deu certo
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Não foi possível", JOptionPane.WARNING_MESSAGE);
        }
    }
}
