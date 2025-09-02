package br.com.service;

import br.com.dao.MedicaoDAO;
import br.com.model.Medicao;
import jakarta.persistence.EntityManager;

import java.util.List;

public class MedicaoService {

    private MedicaoDAO medicaoDAO;

    public MedicaoService(EntityManager em) {
        this.medicaoDAO = new MedicaoDAO(em);
    }

    public void inserir(Medicao medicao) {
        medicaoDAO.cadastrar(medicao);
    }

    public void alterar(Medicao medicao) {
        medicaoDAO.atualizar(medicao);
    }

    public void excluir(Medicao medicao) {
        medicaoDAO.remover(medicao);
    }

    public Medicao buscarMedicaoPorId(Long id) {
        return medicaoDAO.buscarPorId(id);
    }

    public List<Medicao> buscarTodasMedicoes() {
        return medicaoDAO.buscarTodos();
    }
}
