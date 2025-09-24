package dao;

import model.Cargo;
import util.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CargoDAO {

    public boolean inserir(Cargo cargo) throws SQLException {
        String sql = "INSERT INTO cargo (nome, salario) VALUES (?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cargo.getNome());
            stmt.setDouble(2, cargo.getSalario());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean atualizar(Cargo cargo) throws SQLException {
        String sql = "UPDATE cargo SET nome = ?, salario = ? WHERE id_cargo = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cargo.getNome());
            stmt.setDouble(2, cargo.getSalario());
            stmt.setInt(3, cargo.getIdCargo());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deletar(int id) throws SQLException {
        String sql = "DELETE FROM cargo WHERE id_cargo = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    public Cargo buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM cargo WHERE id_cargo = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Cargo c = new Cargo();
                c.setIdCargo(rs.getInt("id_cargo"));
                c.setNome(rs.getString("nome"));
                c.setSalario(rs.getDouble("salario"));
                return c;
            }
        }
        return null;
    }

    public List<Cargo> listarTodos() throws SQLException {
        List<Cargo> lista = new ArrayList<>();
        String sql = "SELECT * FROM cargo";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Cargo c = new Cargo();
                c.setIdCargo(rs.getInt("id_cargo"));
                c.setNome(rs.getString("nome"));
                c.setSalario(rs.getDouble("salario"));
                lista.add(c);
            }
        }
        return lista;
    }
}
