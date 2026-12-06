package com.mecanica.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.mecanica.util.ConnectionFactory;

public class OrdemServicoDAO {

    // C - CRUD (Create)
    public void salvar(OrdemServico os) throws SQLException {
        String sql = "INSERT INTO ordem_servico(id_veiculo, id_servico, data_abertura, valor_total, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, os.getId_veiculo());
            stmt.setInt(2, os.getId_servico());
            stmt.setTimestamp(3, Timestamp.valueOf(os.getData_abertura()));
            stmt.setDouble(4, os.getValor_total());
            stmt.setString(5, os.getStatus());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    os.setId_os(rs.getInt(1));
                }
            }
        }
    }

    // R - CRUD (Read total)
    public List<OrdemServico> listarTodos() throws SQLException {
        List<OrdemServico> ordens = new ArrayList<>();
        String sql = "SELECT * FROM ordem_servico";

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                OrdemServico os = new OrdemServico(
                    rs.getInt("id_os"),
                    rs.getInt("id_veiculo"),
                    rs.getInt("id_servico"),
                    rs.getTimestamp("data_abertura").toLocalDateTime(),
                    rs.getDouble("valor_total"),
                    rs.getString("status")
                );

                ordens.add(os);
            }
        }

        return ordens;
    }

    // R - CRUD (Restore)
    public OrdemServico buscarPorId(int id_os) throws SQLException {
        String sql = "SELECT * FROM ordem_servico WHERE id_os = ?";

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id_os);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new OrdemServico(
                        rs.getInt("id_os"),
                        rs.getInt("id_veiculo"),
                        rs.getInt("id_servico"),
                        rs.getTimestamp("data_abertura").toLocalDateTime(),
                        rs.getDouble("valor_total"),
                        rs.getString("status")
                    );
                }
            }
        }

        return null;
    }

    // U - CRUD (Update)
    public boolean atualizarRegistro(OrdemServico os) throws SQLException {
        String sql = "UPDATE ordem_servico SET id_veiculo = ?, id_servico = ?, valor_total = ?, status = ? WHERE id_os = ?";

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, os.getId_veiculo());
            stmt.setInt(2, os.getId_servico());
            stmt.setDouble(3, os.getValor_total());
            stmt.setString(4, os.getStatus());
            stmt.setInt(5, os.getId_os());

            return stmt.executeUpdate() > 0;
        }
    }

    // D - CRUD (Delete)
    public boolean excluir(int id_os) throws SQLException {
        String sql = "DELETE FROM ordem_servico WHERE id_os = ?";

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id_os);

            return stmt.executeUpdate() > 0;
        }
    }

    // Atualizar status da Ordem de Serviço
    public boolean atualizarStatus(int id_os, String status) throws SQLException {
        String sql = "UPDATE ordem_servico SET status = ? WHERE id_os = ?";

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setInt(2, id_os);

            return stmt.executeUpdate() > 0;
        }
    }
}