package org.example.customer.dao;

import org.example.customer.entity.Usuario;

import javax.ejb.Stateless;
import javax.persistence.TypedQuery;

@Stateless
public class UsuarioDAO extends AbstractJpaDAO<Usuario> {

    public UsuarioDAO() {
        super(Usuario.class);
    }

    public Usuario buscarPorEmail(String email) {
        TypedQuery<Usuario> query = entityManager.createQuery(
                "SELECT u FROM Usuario u WHERE u.email = :email",
                Usuario.class
        );

        query.setParameter("email", email);

        return query.getResultList().isEmpty()
                ? null
                : query.getSingleResult();
    }

    public Usuario buscarPorLogin(String login) {
        TypedQuery<Usuario> query = entityManager.createQuery(
                "SELECT u FROM Usuario u WHERE u.login = :login",
                Usuario.class
        );

        query.setParameter("login", login);

        return query.getResultList().isEmpty()
                ? null
                : query.getSingleResult();
    }
}

