package tela;

import modelo.RepositorioUsuarios;
import modelo.StatusUsuario;
import modelo.Usuario;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

/**
 * A tela de login. Ela confere e-mail e senha e avisa quem entrou.
 * O que acontece depois é decidido por quem criou a tela (parâmetro aoEntrar).
 */
public class TelaLogin extends JFrame {
    private final RepositorioUsuarios usuarios;
    private final Consumer<Usuario> aoEntrar; // "uma ação que recebe um Usuario"
    private final JTextField email = new JTextField(20);
    private final JPasswordField senha = new JPasswordField(20);

    public TelaLogin(RepositorioUsuarios usuarios, Consumer<Usuario> aoEntrar) {
        super("Gestão de Projetos · Entrar");
        this.usuarios = usuarios;
        this.aoEntrar = aoEntrar;

        JButton entrar = new JButton("Entrar");
        entrar.addActionListener(e -> entrar());

        // GridLayout: uma grade; aqui, 5 linhas e 1 coluna, com 6 pixels entre as linhas
        JPanel formulario = new JPanel(new GridLayout(5, 1, 0, 6));
        formulario.setBorder(BorderFactory.createEmptyBorder(24, 32, 24, 32)); // margem
        formulario.add(new JLabel("E-mail"));
        formulario.add(email);
        formulario.add(new JLabel("Senha"));
        formulario.add(senha);
        formulario.add(entrar);

        add(formulario);
        getRootPane().setDefaultButton(entrar); // Enter aperta o botão
        pack(); // a janela fica do tamanho do que tem dentro
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void entrar() {
        Usuario usuario = usuarios.buscarPorEmail(email.getText().trim());
        String digitada = new String(senha.getPassword());

        if (usuario == null || !usuario.verificarSenha(digitada)) {
            avisar("E-mail ou senha incorretos.");
        } else if (usuario.getStatus() != StatusUsuario.ATIVO) {
            avisar("Este usuário não está ativo.");
        } else {
            dispose(); // fecha o login
            aoEntrar.accept(usuario);
        }
    }

    private void avisar(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Não foi possível entrar", JOptionPane.WARNING_MESSAGE);
    }
}
