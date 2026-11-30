package com.mecanica.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.mecanica.util.ConnectionFactory;

public class VeiculoDAO {
    
    // C - CRUD (Create)
    public void salvar(Veiculo veiculo) throws SQLException{
        String sql = "INSERT INTO veiculo(id_cliente, placa, modelo, ano ) values (?,?,?,?)";

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
                stmt.setInt(1,veiculo.getId_cliente());
                stmt.setString(2,veiculo.getPlaca());
                stmt.setString(3,veiculo.getModelo());
                stmt.setInt(4,veiculo.getAno());
                stmt.executeUpdate();

                try(ResultSet rs = stmt.getGeneratedKeys()){
                    if(rs.next()){
                        veiculo.setId_veiculo(rs.getInt(1));
                    }
                }
                
        } 
    }

    // R - CRUD (Restore total)
public List<Veiculo> listarTodos() throws SQLException {
    List<Veiculo> veiculos = new ArrayList<>();
    String sql = "SELECT * FROM veiculo";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            Veiculo v = new Veiculo(
                rs.getInt("id_veiculo"),
                rs.getString("placa"),
                rs.getString("modelo"),
                rs.getInt("ano"),
                rs.getInt("id_cliente")
            );

            veiculos.add(v);
        }
    }

    return veiculos;
}
    

    

    // R - CRUD (Restore com base no id)
    public Veiculo buscarPorId(int id_veiculo) throws SQLException{
        String sql = "Select * from veiculo where id_veiculo = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setInt(1, id_veiculo);
                try(ResultSet rs = stmt.executeQuery()){
                    if (rs.next()) {
                        return new Veiculo(
                            rs.getInt("id_veiculo"),
                            rs.getString("placa"),
                            rs.getString("modelo"),
                            rs.getInt("ano"),
                            rs.getInt("id_cliente")
                        );
                    }
                }
            }
        return null;
    }

    // U - CRUD (Update)
    public boolean atualizarRegistro(Veiculo veiculo) throws SQLException{
        String sql = "UPDATE veiculo set placa = ?, modelo = ?, ano = ?, id_cliente = ? where id_veiculo = ?";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setString(1, veiculo.getPlaca());
                stmt.setString(2, veiculo.getModelo());
                stmt.setInt(3, veiculo.getAno());
                stmt.setInt(4, veiculo.getId_cliente());
                stmt.setInt(5, veiculo.getId_veiculo());
                return stmt.executeUpdate() > 0;
        }
    }

    // D - CRUD (Delete)
    public boolean excluir(int id_veiculo) throws SQLException{
        String sql = "DELETE FROM veiculo where id_veiculo = ?";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setInt(1, id_veiculo);
                return stmt.executeUpdate()> 0;
        }

    }


    // R - CRUD (Buscar por placa)

    public Veiculo buscarPorPlaca(String placa) throws SQLException {
        String sql = "SELECT * FROM veiculo WHERE placa = ?";
        placa = placa.replaceAll("[^a-zA-Z0-9]", "").toUpperCase();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, placa);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Veiculo(
                        rs.getInt("id_veiculo"),
                        rs.getString("placa"),
                        rs.getString("modelo"),
                        rs.getInt("ano"),
                        rs.getInt("id_cliente")
                    );
                }
            }
        }
        return null;
    }


}