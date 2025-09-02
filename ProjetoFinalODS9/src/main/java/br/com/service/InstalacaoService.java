package br.com.service;

import br.com.dao.InstalacaoDAO;
import br.com.model.Instalacao;
import jakarta.persistence.EntityManager;

import java.util.List;

public class InstalacaoService {

    private InstalacaoDAO instalacaoDAO;

    public InstalacaoService(EntityManager em) {
        this.instalacaoDAO = new InstalacaoDAO(em);
    }

    public void inserir(Instalacao instalacao) {
        instalacaoDAO.cadastrar(instalacao);
    }

    public void alterar(Instalacao instalacao) {
        instalacaoDAO.atualizar(instalacao);
    }

    public void excluir(Instalacao instalacao) {
        instalacaoDAO.remover(instalacao);
    }

    public Instalacao buscarInstalacaoPorId(Long id) {
        return instalacaoDAO.buscarPorId(id);
    }

    public List<Instalacao> buscarTodasInstalacoes() {
        return instalacaoDAO.buscarTodos();
    }
}
