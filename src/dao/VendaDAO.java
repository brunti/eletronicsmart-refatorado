package dao;

import model.Venda;
import util.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VendaDAO {

    public boolean inserir(Venda venda) throws SQLException {
        String sql = "INSERT INTO cadastro_venda (data_compra, valor_total, tipo_de_pagamento, cliente_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setTimestamp(1, Timestamp.valueOf(venda.getDataCompra()));
            stmt.setBigDecimal(2, venda.getValorTotal());
            stmt.setString(3, venda.getTipoPagamento());
            if (venda.getClienteId() != null) {
                stmt.setInt(4, venda.getClienteId());
            } else {
                stmt.setNull(4, Types.INTEGER);
            }
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deletar(int id) throws SQLException {
        String sql = "DELETE FROM cadastro_venda WHERE id_venda=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    public Venda buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM cadastro_venda WHERE id_venda=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Venda v = new Venda();
                v.setIdVenda(rs.getInt("id_venda"));
                v.setDataCompra(rs.getTimestamp("data_compra").toLocalDateTime());
                v.setValorTotal(rs.getBigDecimal("valor_total"));
                v.setTipoPagamento(rs.getString("tipo_de_pagamento"));
                v.setClienteId((Integer) rs.getObject("cliente_id"));
                return v;
            }
        }
        return null;
    }

    public List<Venda> listarTodos() throws SQLException {
        List<Venda> lista = new ArrayList<>();
        String sql = "SELECT * FROM cadastro_venda";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Venda v = new Venda();
                v.setIdVenda(rs.getInt("id_venda"));
                v.setDataCompra(rs.getTimestamp("data_compra").toLocalDateTime());
                v.setValorTotal(rs.getBigDecimal("valor_total"));
                v.setTipoPagamento(rs.getString("tipo_de_pagamento"));
                v.setClienteId((Integer) rs.getObject("cliente_id"));
                lista.add(v);
            }
        }
        return lista;
    }
}
