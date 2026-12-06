package com.mecanica.controller;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.mecanica.model.OrdemServico;
import com.mecanica.model.OrdemServicoDAO;
import com.mecanica.model.Servico;
import com.mecanica.model.ServicoDAO;
import com.mecanica.model.VeiculoDAO;

public class OrdemServicoController {

    private final OrdemServicoDAO ordemServicoDAO;
    private final VeiculoDAO veiculoDAO;
    private final ServicoDAO servicoDAO;

    public OrdemServicoController() {
        this.ordemServicoDAO = new OrdemServicoDAO();
        this.veiculoDAO = new VeiculoDAO();
        this.servicoDAO = new ServicoDAO();
    }

    // C - Cadastrar Ordem de Serviço
    public void cadastrarOrdemServico(int id_veiculo, int id_servico) throws SQLException {

        validarVeiculo(id_veiculo);

        Servico servico = validarServico(id_servico);

        double valor_total = servico.getPreco();

        OrdemServico os = new OrdemServico(
            id_veiculo,
            id_servico,
            LocalDateTime.now(),
            valor_total,
            "Em Análise"
        );

        ordemServicoDAO.salvar(os);
    }

    // R - Listar Ordens de Serviço
    public List<OrdemServico> listarOrdensServico() throws SQLException {
        return ordemServicoDAO.listarTodos();
    }

    // R - Buscar Ordem de Serviço
    public OrdemServico buscarOrdemServico(int id_os) throws SQLException {
        validarId(id_os);
        return ordemServicoDAO.buscarPorId(id_os);
    }

    // U - Atualizar Ordem de Serviço
    public boolean atualizarOrdemServico(int id_os, int id_veiculo,
            int id_servico, double valor_total, String status) throws SQLException {

        validarId(id_os);
        validarVeiculo(id_veiculo);
        validarStatus(status);

        Servico servico = validarServico(id_servico);

        validarValorTotal(valor_total, servico.getPreco());

        OrdemServico os = ordemServicoDAO.buscarPorId(id_os);

        if (os == null) {
            return false;
        }

        os.setId_veiculo(id_veiculo);
        os.setId_servico(id_servico);
        os.setValor_total(valor_total);
        os.setStatus(status);

        return ordemServicoDAO.atualizarRegistro(os);
    }

    // D - Excluir Ordem de Serviço
    public boolean deletarOrdemServico(int id_os) throws SQLException {
        validarId(id_os);
        return ordemServicoDAO.excluir(id_os);
    }

    // Alterar status da Ordem de Serviço
    public boolean atualizarStatus(int id_os, String status) throws SQLException {

        validarId(id_os);
        validarStatus(status);

        OrdemServico os = ordemServicoDAO.buscarPorId(id_os);

        if (os == null) {
            return false;
        }

        if ("Concluída".equals(status)) {
            validarServico(os.getId_servico());
        }

        return ordemServicoDAO.atualizarStatus(id_os, status);
    }

    // Finalizar Ordem de Serviço
    public boolean finalizarOrdemServico(int id_os) throws SQLException {
        return atualizarStatus(id_os, "Concluída");
    }

    // Validação de ID
    private void validarId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
    }

    // Validação de veículo
    private void validarVeiculo(int id_veiculo) throws SQLException {

        validarId(id_veiculo);

        if (veiculoDAO.buscarPorId(id_veiculo) == null) {
            throw new IllegalArgumentException("Veículo não encontrado.");
        }
    }

    // Validação de serviço
    private Servico validarServico(int id_servico) throws SQLException {

        validarId(id_servico);

        Servico servico = servicoDAO.buscarPorId(id_servico);

        if (servico == null) {
            throw new IllegalArgumentException("Serviço não encontrado.");
        }

        return servico;
    }

    // RN02 - Validação do valor total
    private void validarValorTotal(double valor_total, double preco_mao_obra) {

        if (!Double.isFinite(valor_total) || valor_total < preco_mao_obra) {
            throw new IllegalArgumentException(
                "O valor total não pode ser inferior ao preço da mão de obra."
            );
        }
    }

    // Validação de status
    private void validarStatus(String status) {

        if (!"Em Análise".equals(status) &&
            !"Em Execução".equals(status) &&
            !"Concluída".equals(status)) {

            throw new IllegalArgumentException("Status inválido.");
        }
    }
}