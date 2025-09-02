package br.com.dao;

import br.com.model.TipoEnergia;
import jakarta.persistence.EntityManager;

import java.util.List;

public class TipoEnergiaDAO {

    private EntityManager em;

    public TipoEnergiaDAO(EntityManager em) {
        this.em = em;
    }

    public void cadastrar(TipoEnergia tipoEnergia) {
        em.getTransaction().begin();
        em.persist(tipoEnergia);
        em.getTransaction().commit();
    }

    public void atualizar(TipoEnergia tipoEnergia) {
        em.getTransaction().begin();
        em.merge(tipoEnergia);
        em.getTransaction().commit();
    }

    public void remover(TipoEnergia tipoEnergia) {
        em.getTransaction().begin();
        TipoEnergia gerenciado = em.merge(tipoEnergia);
        em.remove(gerenciado);
        em.getTransaction().commit();
    }

    public TipoEnergia buscarPorId(Long id) {
        return em.find(TipoEnergia.class, id);
    }

    public List<TipoEnergia> buscarTodos() {
        return em.createQuery("FROM TipoEnergia", TipoEnergia.class).getResultList();
    }
}
