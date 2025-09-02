package br.com.dao;

import br.com.model.Instalacao;
import jakarta.persistence.EntityManager;

import java.util.List;

public class InstalacaoDAO {

    private EntityManager em;

    public InstalacaoDAO(EntityManager em) {
        this.em = em;
    }

    public void cadastrar(Instalacao instalacao) {
        em.getTransaction().begin();
        em.persist(instalacao);
        em.getTransaction().commit();
    }

    public void atualizar(Instalacao instalacao) {
        em.getTransaction().begin();
        em.merge(instalacao);
        em.getTransaction().commit();
    }

    public void remover(Instalacao instalacao) {
        em.getTransaction().begin();
        Instalacao gerenciado = em.merge(instalacao);
        em.remove(gerenciado);
        em.getTransaction().commit();
    }

    public Instalacao buscarPorId(Long id) {
        return em.find(Instalacao.class, id);
    }

    public List<Instalacao> buscarTodos() {
        return em.createQuery("FROM Instalacao", Instalacao.class).getResultList();
    }
}
