package com.mecanica.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.mecanica.util.ConnectionFactory;

public class ClienteDAO {
    
    // C - CRUD (Create)
    public void salvar(Cliente cliente) throws SQLException{
        String sql = "INSERT INTO cliente(nome, telefone) values (?,?)";

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
                stmt.setString(1,cliente.getNome());
                stmt.setString(2,cliente.getTelefone());
                stmt.executeUpdate();

                try(ResultSet rs = stmt.getGeneratedKeys()){
                    if(rs.next()){
                        cliente.setId_cliente(rs.getInt(1));
                    }
                }
                
        } 
    }

    // R - CRUD (Restore total)
    public List<Cliente> listarTodos() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM cliente";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
                while (rs.next()) {
                    Cliente c = new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("nome"),
                        rs.getString("telefone")
                    );
                    clientes.add(c);
                }
            }
        return clientes;
    }

    // R - CRUD (Restore com base no id)
    public Cliente buscarPorId(int id_cliente) throws SQLException{
        String sql = "Select * from cliente where id_cliente = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setInt(1, id_cliente);
                try(ResultSet rs = stmt.executeQuery()){
                    if (rs.next()) {
                        return new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("nome"),
                            rs.getString("telefone")
                        );
                        }
                    }
                }
            return null;
        }

    // U - CRUD (Update)
    public boolean atualizarRegistro(Cliente cliente) throws SQLException{
        String sql = "UPDATE cliente set nome = ?, telefone = ? where id_cliente = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setString(1,cliente.getNome());
                stmt.setString(2,cliente.getTelefone());
                stmt.setInt(3,cliente.getId_cliente());
                return stmt.executeUpdate() > 0;
        }

    }

    // D - CRUD (Delete)
    public boolean excluir(int id_cliente) throws SQLException{
        String sql = "DELETE FROM cliente where id_cliente = ?";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setInt(1, id_cliente);
                return stmt.executeUpdate()> 0;
        }
    }   


    //


}