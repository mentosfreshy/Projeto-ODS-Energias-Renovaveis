package br.com.service;

import br.com.dao.TipoEnergiaDAO;
import br.com.model.TipoEnergia;
import jakarta.persistence.EntityManager;

import java.util.List;

public class TipoEnergiaService {

    private TipoEnergiaDAO tipoEnergiaDAO;

    public TipoEnergiaService(EntityManager em) {
        this.tipoEnergiaDAO = new TipoEnergiaDAO(em);
    }

    public void inserir(TipoEnergia tipoEnergia) {
        tipoEnergiaDAO.cadastrar(tipoEnergia);
    }

    public void alterar(TipoEnergia tipoEnergia) {
        tipoEnergiaDAO.atualizar(tipoEnergia);
    }

    public void excluir(TipoEnergia tipoEnergia) {
        tipoEnergiaDAO.remover(tipoEnergia);
    }

    public TipoEnergia buscarTipoEnergiaPorId(Long id) {
        return tipoEnergiaDAO.buscarPorId(id);
    }

    public List<TipoEnergia> buscarTodosTiposEnergia() {
        return tipoEnergiaDAO.buscarTodos();
    }
}
