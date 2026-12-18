package org.example.customer.dao;

import org.example.customer.entity.Cliente;
import javax.ejb.Stateless;
import java.util.List;

@Stateless
public class ClienteDAO extends AbstractJpaDAO<Cliente> {

    public ClienteDAO() {
        super(Cliente.class);
    }

    public Cliente buscarPorEmail(String email) {

        List<Cliente> resultados = entityManager
                .createQuery(
                        "SELECT c FROM Cliente c WHERE c.email = :email",
                        Cliente.class
                )
                .setParameter("email", email)
                .setMaxResults(1)
                .getResultList();

        return resultados.isEmpty() ? null : resultados.get(0);
    }
}

