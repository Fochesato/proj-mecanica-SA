package com.mecanica.controller;

import java.sql.SQLException;
import java.util.List;

import com.mecanica.model.Veiculo;
import com.mecanica.model.VeiculoDAO;

public class VeiculoController {
    private final VeiculoDAO veiculoDAO;

    public VeiculoController() {
        this.veiculoDAO = new VeiculoDAO();
    }

    private void validarPlaca(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe a placa do veículo.");
        }

        placa = placa.replaceAll("[^a-zA-Z0-9]", "").toUpperCase();

        if (!placa.matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}")) {
            throw new IllegalArgumentException("Placa inválida.");
        }
    }

    public void cadastrarVeiculo(String placa, String modelo, int ano, Integer id_cliente) throws SQLException {
        validarPlaca(placa);
        Veiculo veiculo = new Veiculo(placa, modelo, ano, id_cliente);
        veiculoDAO.salvar(veiculo);
    }

    public List<Veiculo> listarVeiculos() throws SQLException {
        return veiculoDAO.listarTodos();
    }

    public Veiculo buscarVeiculo(int id_veiculo) throws SQLException {
        return veiculoDAO.buscarPorId(id_veiculo);
    }

    public Veiculo buscarVeiculoPorPlaca(String placa) throws SQLException {
        validarPlaca(placa);
        return veiculoDAO.buscarPorPlaca(placa);
    }

    public boolean atualizarVeiculo(int id_veiculo, String placa, String modelo, int ano, Integer id_cliente)
            throws SQLException {
        Veiculo veiculo = new Veiculo(id_veiculo, placa, modelo, ano, id_cliente);
        validarPlaca(placa);

        return veiculoDAO.atualizarRegistro(veiculo);
    }

    public boolean deletarVeiculo(int id_veiculo) throws SQLException {
        return veiculoDAO.excluir(id_veiculo);
    }

}
