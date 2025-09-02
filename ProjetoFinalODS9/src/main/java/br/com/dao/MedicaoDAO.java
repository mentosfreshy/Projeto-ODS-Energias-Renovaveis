package br.com.dao;

import br.com.model.Medicao;
import jakarta.persistence.EntityManager;

import java.util.List;

public class MedicaoDAO {

    private EntityManager em;

    public MedicaoDAO(EntityManager em) {
        this.em = em;
    }

    public void cadastrar(Medicao medicao) {
        em.getTransaction().begin();
        em.persist(medicao);
        em.getTransaction().commit();
    }

    public void atualizar(Medicao medicao) {
        em.getTransaction().begin();
        em.merge(medicao);
        em.getTransaction().commit();
    }

    public void remover(Medicao medicao) {
        em.getTransaction().begin();
        Medicao gerenciado = em.merge(medicao);
        em.remove(gerenciado);
        em.getTransaction().commit();
    }

    public Medicao buscarPorId(Long id) {
        return em.find(Medicao.class, id);
    }

    public List<Medicao> buscarTodos() {
        return em.createQuery("FROM Medicao", Medicao.class).getResultList();
    }
}
