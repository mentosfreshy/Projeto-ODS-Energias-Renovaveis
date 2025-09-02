package br.com.service;

import br.com.dao.LeituraInstalacaoDAO;
import br.com.model.LeituraInstalacao;
import jakarta.persistence.EntityManager;

import java.util.List;

public class LeituraInstalacaoService {

    private LeituraInstalacaoDAO leituraInstalacaoDAO;

    public LeituraInstalacaoService(EntityManager em) {
        this.leituraInstalacaoDAO = new LeituraInstalacaoDAO(em);
    }

    public void inserir(LeituraInstalacao leituraInstalacao) {
        leituraInstalacaoDAO.cadastrar(leituraInstalacao);
    }

    public void alterar(LeituraInstalacao leituraInstalacao) {
        leituraInstalacaoDAO.atualizar(leituraInstalacao);
    }

    public void excluir(LeituraInstalacao leituraInstalacao) {
        leituraInstalacaoDAO.remover(leituraInstalacao);
    }

    public LeituraInstalacao buscarLeituraPorId(Long id) {
        return leituraInstalacaoDAO.buscarPorId(id);
    }

    public List<LeituraInstalacao> buscarTodasLeituras() {
        return leituraInstalacaoDAO.buscarTodos();
    }
}
