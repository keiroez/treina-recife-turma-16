package tela;

import modelo.Projeto;
import modelo.StatusProjeto;
import modelo.StatusTarefa;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * O painel inicial: quatro cartões com números calculados na hora.
 */
public class PainelInicial extends JPanel {
    private final List<Projeto> projetos;
    private final JLabel pendentes = new JLabel();
    private final JLabel andamento = new JLabel();
    private final JLabel concluidas = new JLabel();
    private final JLabel ativos = new JLabel();

    public PainelInicial(List<Projeto> projetos) {
        super(new GridLayout(2, 2, 12, 12));
        this.projetos = projetos;
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        add(cartao("Tarefas pendentes", pendentes, new Color(46, 125, 50)));
        add(cartao("Em andamento", andamento, new Color(21, 101, 192)));
        add(cartao("Concluídas", concluidas, new Color(198, 40, 40)));
        add(cartao("Projetos ativos", ativos, new Color(191, 80, 0)));
        atualizar();
    }

    // um método para não repetir o mesmo código quatro vezes
    private JPanel cartao(String titulo, JLabel numero, Color cor) {
        JLabel rotulo = new JLabel(titulo, SwingConstants.CENTER);
        rotulo.setForeground(Color.WHITE);
        numero.setForeground(Color.WHITE);
        numero.setHorizontalAlignment(SwingConstants.CENTER);
        numero.setFont(numero.getFont().deriveFont(42f));

        JPanel cartao = new JPanel(new BorderLayout());
        cartao.setBackground(cor);
        cartao.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        cartao.add(numero, BorderLayout.CENTER);
        cartao.add(rotulo, BorderLayout.SOUTH);
        return cartao;
    }

    public void atualizar() {
        int totalPendentes = 0;
        int totalAndamento = 0;
        int totalConcluidas = 0;
        int totalAtivos = 0;
        for (Projeto p : projetos) {
            totalPendentes += p.tarefasPorStatus(StatusTarefa.PENDENTE).size();
            totalAndamento += p.tarefasPorStatus(StatusTarefa.FAZENDO).size();
            totalConcluidas += p.tarefasPorStatus(StatusTarefa.CONCLUIDA).size();
            if (p.getStatus() == StatusProjeto.ATIVO) {
                totalAtivos++;
            }
        }
        pendentes.setText(String.valueOf(totalPendentes));
        andamento.setText(String.valueOf(totalAndamento));
        concluidas.setText(String.valueOf(totalConcluidas));
        ativos.setText(String.valueOf(totalAtivos));
    }
}
