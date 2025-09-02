package br.com.service;

import br.com.dao.ClienteDAO;
import br.com.model.Cliente;
import jakarta.persistence.EntityManager;

import java.util.List;

public class ClienteService {

    private ClienteDAO clienteDAO;

    public ClienteService(EntityManager em) {
        this.clienteDAO = new ClienteDAO(em);
    }

    public void inserir(Cliente cliente) {
        clienteDAO.cadastrar(cliente);
    }

    public void alterar(Cliente cliente) {
        clienteDAO.atualizar(cliente);
    }

    public void excluir(Cliente cliente) {
        clienteDAO.remover(cliente);
    }

    public Cliente buscarClientePorId(Long id) {
        return clienteDAO.buscarPorId(id);
    }

    public List<Cliente> buscarTodosClientes() {
        return clienteDAO.buscarTodos();
    }
}
