package br.com.dao;

import br.com.model.Cliente;
import jakarta.persistence.EntityManager;

import java.util.List;

public class ClienteDAO {

    private EntityManager em;

    public ClienteDAO(EntityManager em) {
        this.em = em;
    }

    public void cadastrar(Cliente cliente) {
        em.getTransaction().begin();
        em.persist(cliente);
        em.getTransaction().commit();
    }

    public void atualizar(Cliente cliente) {
        em.getTransaction().begin();
        em.merge(cliente);
        em.getTransaction().commit();
    }

    public void remover(Cliente cliente) {
        em.getTransaction().begin();
        Cliente gerenciado = em.merge(cliente);
        em.remove(gerenciado);
        em.getTransaction().commit();
    }

    public Cliente buscarPorId(Long id) {
        return em.find(Cliente.class, id);
    }

    public List<Cliente> buscarTodos() {
        return em.createQuery("FROM Cliente", Cliente.class).getResultList();
    }
}
