package br.com.dao;

import br.com.model.LeituraInstalacao;
import jakarta.persistence.EntityManager;

import java.util.List;

public class LeituraInstalacaoDAO {

    private EntityManager em;

    public LeituraInstalacaoDAO(EntityManager em) {
        this.em = em;
    }

    public void cadastrar(LeituraInstalacao leitura) {
        em.getTransaction().begin();
        em.persist(leitura);
        em.getTransaction().commit();
    }

    public void atualizar(LeituraInstalacao leitura) {
        em.getTransaction().begin();
        em.merge(leitura);
        em.getTransaction().commit();
    }

    public void remover(LeituraInstalacao leitura) {
        em.getTransaction().begin();
        LeituraInstalacao gerenciado = em.merge(leitura);
        em.remove(gerenciado);
        em.getTransaction().commit();
    }

    public LeituraInstalacao buscarPorId(Long id) {
        return em.find(LeituraInstalacao.class, id);
    }

    public List<LeituraInstalacao> buscarTodos() {
        return em.createQuery("FROM LeituraInstalacao", LeituraInstalacao.class).getResultList();
    }
}
