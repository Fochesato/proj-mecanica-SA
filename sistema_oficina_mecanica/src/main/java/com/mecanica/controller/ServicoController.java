package com.mecanica.controller;

import java.sql.SQLException;
import java.util.List;

import com.mecanica.model.Servico;
import com.mecanica.model.ServicoDAO;

public class ServicoController {
    private final ServicoDAO servicoDAO;

    public ServicoController() {
        this.servicoDAO = new ServicoDAO();
    }

    public void cadastrarServico(String descricao, Double preco) throws SQLException {
        validarDescricao(descricao);
        validarPreco(preco);

        Servico servico = new Servico(descricao, preco);
        servicoDAO.salvar(servico);
    }

    public List<Servico> listarServicos() throws SQLException {
        return servicoDAO.listarTodos();
    }

    public Servico buscarServico(int id_servico) throws SQLException {
        validarId(id_servico);
        return servicoDAO.buscarPorId(id_servico);
    }

    public boolean atualizarServico(int id_servico, String descricao, Double preco) throws SQLException {
        validarId(id_servico);
        validarDescricao(descricao);
        validarPreco(preco);

        Servico servico = new Servico(id_servico, descricao, preco);
        return servicoDAO.atualizarRegistro(servico);
    }

    public boolean deletarServico(int id_servico) throws SQLException {
        validarId(id_servico);
        return servicoDAO.excluir(id_servico);
    }

    private void validarPreco(Double preco) {
        if (preco == null || !Double.isFinite(preco) || preco < 0) {
            throw new IllegalArgumentException(
                "Preço inválido. Informe um valor maior ou igual a zero."
            );
        }
    }

    private void validarDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException(
                "A descrição do serviço não pode ser vazia."
            );
        }
    }

    private void validarId(int id_servico) {
        if (id_servico <= 0) {
            throw new IllegalArgumentException(
                "ID do serviço inválido."
            );
        }
    }
}