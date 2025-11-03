package com.sorveteria.dao;

import com.sorveteria.modelo.Sabor;
import com.sorveteria.modelo.Usuario;
import com.sorveteria.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SaborDAO {
    
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public void cadastrar(Sabor sabor) {
        String sql = "INSERT INTO Sabor (nome, descricao, precoPorKg, estoqueKg, idUsuarioCadastro) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            stmt.setString(1, sabor.getNome());
            stmt.setString(2, sabor.getDescricao());
            stmt.setDouble(3, sabor.getPrecoPorKg());
            stmt.setDouble(4, sabor.getEstoqueKg());
            stmt.setInt(5, sabor.getUsuarioCadastro().getIdUsuario());
            stmt.executeUpdate();

            rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                sabor.setIdSabor(rs.getInt(1));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar sabor: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                 System.err.println("Erro ao fechar recursos: " + e.getMessage());
            }
            DatabaseConnection.closeConnection(conn);
        }
    }

    private Sabor criarSabor(ResultSet rs) throws SQLException {
        Sabor sabor = new Sabor();
        sabor.setIdSabor(rs.getInt("idSabor"));
        sabor.setNome(rs.getString("nome"));
        sabor.setDescricao(rs.getString("descricao"));
        sabor.setPrecoPorKg(rs.getDouble("precoPorKg"));
        sabor.setEstoqueKg(rs.getDouble("estoqueKg"));
        
        int idUsuario = rs.getInt("idUsuarioCadastro");
        Usuario usuario = usuarioDAO.buscarPorId(idUsuario); 
        sabor.setUsuarioCadastro(usuario);
        
        return sabor;
    }

    public List<Sabor> listarTodos() {
        List<Sabor> sabores = new ArrayList<>();
        String sql = "SELECT * FROM Sabor";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                sabores.add(criarSabor(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar sabores: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                 System.err.println("Erro ao fechar recursos: " + e.getMessage());
            }
            DatabaseConnection.closeConnection(conn);
        }
        return sabores;
    }

    public Sabor buscarPorId(int idSabor) {
        String sql = "SELECT * FROM Sabor WHERE idSabor = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Sabor sabor = null;

        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idSabor);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                sabor = criarSabor(rs);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar sabor por ID: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                 System.err.println("Erro ao fechar recursos: " + e.getMessage());
            }
            DatabaseConnection.closeConnection(conn);
        }
        return sabor;
    }

    public void atualizar(Sabor sabor) {
        String sql = "UPDATE Sabor SET nome = ?, descricao = ?, precoPorKg = ?, estoqueKg = ?, idUsuarioCadastro = ? WHERE idSabor = ?";
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, sabor.getNome());
            stmt.setString(2, sabor.getDescricao());
            stmt.setDouble(3, sabor.getPrecoPorKg());
            stmt.setDouble(4, sabor.getEstoqueKg());
            stmt.setInt(5, sabor.getUsuarioCadastro().getIdUsuario());
            stmt.setInt(6, sabor.getIdSabor());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar sabor: " + e.getMessage());
        } finally {
            try {
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                 System.err.println("Erro ao fechar recursos: " + e.getMessage());
            }
            DatabaseConnection.closeConnection(conn);
        }
    }

    public void excluir(int idSabor) {
        String sql = "DELETE FROM Sabor WHERE idSabor = ?";
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idSabor);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao excluir sabor: " + e.getMessage());
        } finally {
            try {
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                 System.err.println("Erro ao fechar recursos: " + e.getMessage());
            }
            DatabaseConnection.closeConnection(conn);
        }
    }
}