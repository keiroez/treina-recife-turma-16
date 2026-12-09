import javax.swing.*;
import java.awt.*;

/**
 * Passo 1 · Uma janela com um texto e um botão.
 */
public class PrimeiraJanela {
    public static void main(String[] args) {
        // janelas Swing são criadas pela "thread da interface"
        SwingUtilities.invokeLater(() -> {
            JFrame janela = new JFrame("Minha primeira janela");
            JLabel texto = new JLabel("Ninguém clicou ainda.");
            JButton botao = new JButton("Clique aqui");

            // "quando clicar, faça isto"
            botao.addActionListener(e -> texto.setText("Funcionou!"));

            janela.setLayout(new FlowLayout()); // um componente ao lado do outro
            janela.add(texto);
            janela.add(botao);

            janela.setSize(320, 120);
            janela.setLocationRelativeTo(null); // no meio da tela do computador
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            janela.setVisible(true); // sempre por último
        });
    }
}
