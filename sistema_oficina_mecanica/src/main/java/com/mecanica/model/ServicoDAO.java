package com.mecanica.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.mecanica.util.ConnectionFactory;

public class ServicoDAO {
    
    // C - CRUD (Create)
    public void salvar(Servico servico) throws SQLException{
        String sql = "INSERT INTO servico(descricao, preco_mao_obra) values (?,?)";
        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
                stmt.setString(1,servico.getDescricao());
                stmt.setDouble(2,servico.getPreco());
                stmt.executeUpdate();

                try(ResultSet rs = stmt.getGeneratedKeys()){
                    if(rs.next()){
                        servico.setId_servico(rs.getInt(1));
                    }
                }
                
        } 
    }

    // R - CRUD (Restore total)
    public List<Servico> listarTodos() throws SQLException {
        List<Servico> servicos = new ArrayList<>();
        String sql = "SELECT * FROM servico";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
                while (rs.next()) {
                    Servico s = new Servico(
                        rs.getInt("id_servico"),
                        rs.getString("descricao"),
                        rs.getDouble("preco_mao_obra")
                    );
                    servicos.add(s);
                }
            }
        return servicos;
    }

    // R - CRUD (Restore com base no id)
    public Servico buscarPorId(int id_servico) throws SQLException{
        String sql = "Select * from servico where id_servico = ?";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setInt(1, id_servico);
                try(ResultSet rs = stmt.executeQuery()){
                    if (rs.next()) {
                        return new Servico(
                            rs.getInt("id_servico"),
                            rs.getString("descricao"),
                            rs.getDouble("preco_mao_obra")
                        );
                    }
                }
            }
        return null;
    }


    // U - CRUD (Update)
    public boolean atualizarRegistro(Servico servico) throws SQLException{
        String sql = "UPDATE servico set descricao = ?, preco_mao_obra = ? where id_servico = ?";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setString(1,servico.getDescricao());
                stmt.setDouble(2,servico.getPreco());
                stmt.setInt(3,servico.getId_servico());
                return stmt.executeUpdate() > 0;
        }

    }

    // D - CRUD (Delete)
    public boolean excluir(int id_servico) throws SQLException{
        String sql = "DELETE FROM servico where id_servico = ?";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setInt(1, id_servico);
                return stmt.executeUpdate()> 0;
        }
    }   





}