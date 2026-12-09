package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Guarda e busca usuários em memória.
 * No Spring, esta classe vira um Repository e o banco de dados faz este trabalho.
 */
public class RepositorioUsuarios {
    private List<Usuario> usuarios = new ArrayList<>();

    public void salvar(Usuario u) {
        if (buscarPorCpf(u.getCpf()) != null) {
            throw new IllegalArgumentException("CPF já cadastrado: " + u.getCpf());
        }
        usuarios.add(u);
    }

    public Usuario buscarPorCpf(String cpf) {
        for (Usuario u : usuarios) {
            if (u.getCpf().equals(cpf)) { // texto se compara com equals, não com ==
                return u;
            }
        }
        return null;
    }

    // novo: a tela de login procura pelo e-mail
    public Usuario buscarPorEmail(String email) {
        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                return u;
            }
        }
        return null;
    }

    public List<Usuario> listarAtivos() {
        List<Usuario> ativos = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (u.getStatus() == StatusUsuario.ATIVO) { // enum pode usar ==
                ativos.add(u);
            }
        }
        return ativos;
    }

    public boolean remover(String cpf) {
        Usuario u = buscarPorCpf(cpf);
        if (u == null) {
            return false;
        }
        usuarios.remove(u);
        return true;
    }

    public int total() {
        return usuarios.size();
    }
}
