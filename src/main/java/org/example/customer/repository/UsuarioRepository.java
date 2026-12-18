package org.example.customer.repository;

import org.example.customer.dao.UsuarioDAO;
import org.example.customer.entity.Usuario;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import java.util.List;

@Stateless
public class UsuarioRepository {

    @EJB
    private UsuarioDAO usuarioDAO;

    public void salvar(Usuario usuario) {
        usuarioDAO.salvar(usuario);
    }

    public Usuario atualizar(Usuario usuario) {
        return usuarioDAO.atualizar(usuario);
    }

    public void excluir(Long id) {
        usuarioDAO.remover(id);
    }

    public Usuario buscarPorId(Long id) {
        return usuarioDAO.buscarPorId(id);
    }

    public Usuario buscarPorEmail(String email) {
        return usuarioDAO.buscarPorEmail(email);
    }

    public Usuario buscarPorLogin(String login) {
        return usuarioDAO.buscarPorLogin(login);
    }

    public List<Usuario> listarTodos() {
        return usuarioDAO.listarTodos();
    }
}
