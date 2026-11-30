package com.mecanica.controller;

import java.sql.SQLException;
import java.util.List;

import com.mecanica.model.Cliente;
import com.mecanica.model.ClienteDAO;

public class ClienteController {
    private final ClienteDAO clienteDAO;

    public ClienteController() {
        this.clienteDAO = new ClienteDAO();
    }

    private void validarTelefone(String telefone) {
        if (telefone == null || !telefone.matches("[0-9]{10,11}")) {
            throw new IllegalArgumentException("Telefone inválido. Informe o DDD e o número.");
        }
    }

    public void cadastrarCliente(String nome, String telefone) throws SQLException {
        Cliente cliente = new Cliente(nome, telefone);
        validarTelefone(telefone);

        clienteDAO.salvar(cliente);

    }

    public List<Cliente> listarClientes() throws SQLException {
        return clienteDAO.listarTodos();

    }

    public Cliente buscarCliente(int id_cliente) throws SQLException {
        return clienteDAO.buscarPorId(id_cliente);
    }

    public boolean atualizarCliente(int id_cliente, String nome, String telefone) throws SQLException {
        Cliente cliente = new Cliente(id_cliente, nome, telefone);
        validarTelefone(telefone);

        return clienteDAO.atualizarRegistro(cliente);
    }

    public boolean deletarCliente(int id_cliente) throws SQLException {
        return clienteDAO.excluir(id_cliente);
    }

}
