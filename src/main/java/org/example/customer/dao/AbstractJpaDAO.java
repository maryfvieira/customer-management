package org.example.customer.dao;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.lang.reflect.ParameterizedType;
import java.util.List;

public abstract class AbstractJpaDAO<T> implements GenericDAO<T> {

    @PersistenceContext(unitName = "CustomerPU")
    protected EntityManager entityManager;

    private final Class<T> entityClass;

    protected AbstractJpaDAO(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    @Override
    public void salvar(T entity) {
        entityManager.persist(entity);
    }

    @Override
    public T atualizar(T entity) {
        return entityManager.merge(entity);
    }

    @Override
    public void remover(Long id) {
        T entity = buscarPorId(id);

        if (entity != null) {
            entityManager.remove(entity);
        }
    }

    @Override
    public T buscarPorId(Long id) {
        return entityManager.find(entityClass, id);
    }

    @Override
    public List<T> listarTodos() {
        String jpql = "SELECT e FROM " + entityClass.getSimpleName() + " e";

        return entityManager
                .createQuery(jpql, entityClass)
                .getResultList();
    }
}
