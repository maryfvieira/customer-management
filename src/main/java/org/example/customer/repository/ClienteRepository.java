package org.example.customer.repository;

import org.example.customer.dao.ClienteDAO;
import org.example.customer.entity.Cliente;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import java.util.List;

@Stateless
public class ClienteRepository {

    @EJB
    private ClienteDAO clienteDAO;

    public void salvar(Cliente cliente) {
        clienteDAO.salvar(cliente);
    }

    public Cliente atualizar(Cliente cliente) {
        return clienteDAO.atualizar(cliente);
    }

    public void remover(Long id) {
        clienteDAO.remover(id);
    }

    public Cliente buscarPorId(Long id) {
        return clienteDAO.buscarPorId(id);
    }

    public Cliente buscarPorEmail(String email) {
        return clienteDAO.buscarPorEmail(email);
    }

    public List<Cliente> listarTodos() {
        return clienteDAO.listarTodos();
    }
}
