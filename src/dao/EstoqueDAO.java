package dao;

import model.Estoque;
import util.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstoqueDAO {

    public boolean atualizarQuantidade(int idEstoque, int quantidade) throws SQLException {
        String sql = "UPDATE estoque SET quantidade_em_estoque=? WHERE id_estoque=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, quantidade);
            stmt.setInt(2, idEstoque);
            return stmt.executeUpdate() > 0;
        }
    }

    public Estoque buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM estoque WHERE id_estoque=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Estoque e = new Estoque();
                e.setIdEstoque(rs.getInt("id_estoque"));
                e.setQuantidadeEmEstoque(rs.getInt("quantidade_em_estoque"));
                return e;
            }
        }
        return null;
    }

    public List<Estoque> listarTodos() throws SQLException {
        List<Estoque> lista = new ArrayList<>();
        String sql = "SELECT * FROM estoque";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Estoque e = new Estoque();
                e.setIdEstoque(rs.getInt("id_estoque"));
                e.setQuantidadeEmEstoque(rs.getInt("quantidade_em_estoque"));
                lista.add(e);
            }
        }
        return lista;
    }
}
