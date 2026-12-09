package tela;

import modelo.Prioridade;
import modelo.Projeto;
import modelo.RepositorioUsuarios;
import modelo.StatusTarefa;
import modelo.Tarefa;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * A lista de tarefas, com filtros e botões de ação.
 */
public class PainelTarefas extends JPanel {
    private final RepositorioUsuarios usuarios;
    private final List<Projeto> projetos;
    private final List<Tarefa> visiveis = new ArrayList<>(); // o que está na tabela, na mesma ordem
    private final JComboBox<Object> filtroStatus = new JComboBox<>();
    private final JComboBox<Object> filtroPrioridade = new JComboBox<>();
    private final JComboBox<String> filtroProjeto = new JComboBox<>();
    private final DefaultTableModel dados = new DefaultTableModel(
            new Object[]{"Título", "Projeto", "Prioridade", "Status", "Responsável"}, 0) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };
    private final JTable tabela = new JTable(dados);

    public PainelTarefas(RepositorioUsuarios usuarios, List<Projeto> projetos) {
        super(new BorderLayout());
        this.usuarios = usuarios;
        this.projetos = projetos;

        // a primeira opção de cada filtro é "não filtrar"
        filtroStatus.addItem("Todos");
        for (StatusTarefa s : StatusTarefa.values()) {
            filtroStatus.addItem(s);
        }
        filtroPrioridade.addItem("Todas");
        for (Prioridade p : Prioridade.values()) {
            filtroPrioridade.addItem(p);
        }
        filtroProjeto.addItem("Todos");
        for (Projeto p : projetos) {
            filtroProjeto.addItem(p.getNome());
        }
        filtroStatus.addActionListener(e -> atualizar());
        filtroPrioridade.addActionListener(e -> atualizar());
        filtroProjeto.addActionListener(e -> atualizar());

        JPanel filtros = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filtros.add(new JLabel("Status"));
        filtros.add(filtroStatus);
        filtros.add(new JLabel("Prioridade"));
        filtros.add(filtroPrioridade);
        filtros.add(new JLabel("Projeto"));
        filtros.add(filtroProjeto);

        JButton nova = new JButton("Nova tarefa");
        nova.addActionListener(e -> novaTarefa());
        JButton iniciar = new JButton("Iniciar");
        iniciar.addActionListener(e -> iniciarSelecionada());
        JButton concluir = new JButton("Concluir");
        concluir.addActionListener(e -> concluirSelecionada());
        JButton excluir = new JButton("Excluir");
        excluir.addActionListener(e -> excluirSelecionada());

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        acoes.add(nova);
        acoes.add(iniciar);
        acoes.add(concluir);
        acoes.add(excluir);

        add(filtros, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(acoes, BorderLayout.SOUTH);
        atualizar();
    }

    public void atualizar() {
        dados.setRowCount(0);
        visiveis.clear();
        for (Projeto projeto : projetos) {
            for (Tarefa t : projeto.getTarefas()) {
                if (passaNosFiltros(t)) {
                    visiveis.add(t);
                    dados.addRow(new Object[]{t.getTitulo(), projeto.getNome(), t.getPrioridade(),
                            t.getStatus(), t.getResponsavel().getNome()});
                }
            }
        }
    }

    private boolean passaNosFiltros(Tarefa t) {
        Object status = filtroStatus.getSelectedItem();
        Object prioridade = filtroPrioridade.getSelectedItem();
        int posicao = filtroProjeto.getSelectedIndex();

        // se o item escolhido for um texto ("Todos"), qualquer valor serve
        boolean statusOk = status instanceof String || status == t.getStatus();
        boolean prioridadeOk = prioridade instanceof String || prioridade == t.getPrioridade();
        // posição 0 é "Todos"; o projeto da posição 1 é o primeiro da lista (índice 0)
        boolean projetoOk = posicao <= 0 || projetos.get(posicao - 1) == t.getProjeto();
        return statusOk && prioridadeOk && projetoOk;
    }

    private void novaTarefa() {
        DialogoNovaTarefa dialogo = new DialogoNovaTarefa(
                SwingUtilities.getWindowAncestor(this), projetos, usuarios.listarAtivos());
        dialogo.setVisible(true); // o programa espera aqui até o diálogo fechar
        atualizar();
    }

    private Tarefa selecionada() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma tarefa na tabela.");
            return null;
        }
        return visiveis.get(linha);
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

    private void excluirSelecionada() {
        Tarefa t = selecionada();
        if (t == null) {
            return;
        }
        int resposta = JOptionPane.showConfirmDialog(this, "Excluir \"" + t.getTitulo() + "\"?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (resposta != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            t.getProjeto().removerTarefa(t);
            atualizar();
        } catch (IllegalStateException ex) {
            avisar(ex.getMessage());
        }
    }

    private void avisar(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Não foi possível", JOptionPane.WARNING_MESSAGE);
    }
}
