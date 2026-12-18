package org.example.customer.dao;

import java.util.List;

public interface GenericDAO<T> {
    void salvar(T entity);
    T atualizar(T entity);
    void remover(Long id);
    T buscarPorId(Long id);
    List<T> listarTodos();
}
