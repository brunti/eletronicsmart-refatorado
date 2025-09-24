package dao;

import model.Produto;
import util.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    public boolean inserir(Produto produto) throws SQLException {
        String sql = "INSERT INTO cadastro_produtos (nome_do_produto, descricao, fabricante, estoque_id, quantidade) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getDescricao());
            stmt.setString(3, produto.getFabricante());
            stmt.setInt(4, produto.getEstoqueId());
            stmt.setString(5, produto.getQuantidade());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean atualizar(Produto produto) throws SQLException {
        String sql = "UPDATE cadastro_produtos SET nome_do_produto=?, descricao=?, fabricante=?, estoque_id=?, quantidade=? WHERE id_produto=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getDescricao());
            stmt.setString(3, produto.getFabricante());
            stmt.setInt(4, produto.getEstoqueId());
            stmt.setString(5, produto.getQuantidade());
            stmt.setInt(6, produto.getId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deletar(int id) throws SQLException {
        String sql = "DELETE FROM cadastro_produtos WHERE id_produto=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    public Produto buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM cadastro_produtos WHERE id_produto=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Produto p = new Produto();
                p.setId(rs.getInt("id_produto"));
                p.setNome(rs.getString("nome_do_produto"));
                p.setDescricao(rs.getString("descricao"));
                p.setFabricante(rs.getString("fabricante"));
                p.setEstoqueId(rs.getInt("estoque_id"));
                p.setQuantidade(rs.getString("quantidade"));
                return p;
            }
        }
        return null;
    }

    public List<Produto> listarTodos() throws SQLException {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT * FROM cadastro_produtos";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Produto p = new Produto();
                p.setId(rs.getInt("id_produto"));
                p.setNome(rs.getString("nome_do_produto"));
                p.setDescricao(rs.getString("descricao"));
                p.setFabricante(rs.getString("fabricante"));
                p.setEstoqueId(rs.getInt("estoque_id"));
                p.setQuantidade(rs.getString("quantidade"));
                lista.add(p);
            }
        }
        return lista;
    }

    // Suporte para ProdutoService
    public List<Produto> listarPorStatus(String status) throws SQLException {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT * FROM cadastro_produtos WHERE status=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Produto p = new Produto();
                p.setId(rs.getInt("id_produto"));
                p.setNome(rs.getString("nome_do_produto"));
                p.setDescricao(rs.getString("descricao"));
                p.setFabricante(rs.getString("fabricante"));
                p.setEstoqueId(rs.getInt("estoque_id"));
                p.setQuantidade(rs.getString("quantidade"));
                lista.add(p);
            }
        }
        return lista;
    }
    
    public List<Produto> listarEstoque() throws SQLException {
    List<Produto> lista = new ArrayList<>();
    String sql = "SELECT id_produto, nome_do_produto, descricao, fabricante, estoque_id, quantidade FROM cadastro_produtos";

    try (Connection conn = Conexao.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            Produto p = new Produto();
            p.setIdProduto(rs.getInt("id_produto"));
            p.setNome(rs.getString("nome_do_produto"));
            p.setDescricao(rs.getString("descricao"));
            p.setFabricante(rs.getString("fabricante"));
            p.setEstoqueId(rs.getInt("estoque_id"));
            p.setQuantidade(rs.getString("quantidade"));

            lista.add(p);
        }
    }
    return lista;
}

}
