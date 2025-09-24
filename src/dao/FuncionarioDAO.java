package dao;

import model.Funcionario;
import util.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {

    public boolean inserir(Funcionario funcionario) throws SQLException {
        String sql = "INSERT INTO cadastro_funcionario (nome, sobrenome, cpf, email, logradouro, bairro, cidade, estado, cep, telefone, cargo_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getSobrenome());
            stmt.setString(3, funcionario.getCpf());
            stmt.setString(4, funcionario.getEmail());
            stmt.setString(5, funcionario.getLogradouro());
            stmt.setString(6, funcionario.getBairro());
            stmt.setString(7, funcionario.getCidade());
            stmt.setString(8, funcionario.getEstado());
            stmt.setString(9, funcionario.getCep());
            stmt.setString(10, funcionario.getTelefone());
            stmt.setInt(11, funcionario.getCargoId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean atualizar(Funcionario funcionario) throws SQLException {
        String sql = "UPDATE cadastro_funcionario SET nome=?, sobrenome=?, cpf=?, email=?, logradouro=?, bairro=?, cidade=?, estado=?, cep=?, telefone=?, cargo_id=? WHERE id_funcionario=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getSobrenome());
            stmt.setString(3, funcionario.getCpf());
            stmt.setString(4, funcionario.getEmail());
            stmt.setString(5, funcionario.getLogradouro());
            stmt.setString(6, funcionario.getBairro());
            stmt.setString(7, funcionario.getCidade());
            stmt.setString(8, funcionario.getEstado());
            stmt.setString(9, funcionario.getCep());
            stmt.setString(10, funcionario.getTelefone());
            stmt.setInt(11, funcionario.getCargoId());
            stmt.setInt(12, funcionario.getIdFuncionario());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deletar(int id) throws SQLException {
        String sql = "DELETE FROM cadastro_funcionario WHERE id_funcionario=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    public Funcionario buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM cadastro_funcionario WHERE id_funcionario=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Funcionario f = new Funcionario();
                f.setIdFuncionario(rs.getInt("id_funcionario"));
                f.setNome(rs.getString("nome"));
                f.setSobrenome(rs.getString("sobrenome"));
                f.setCpf(rs.getString("cpf"));
                f.setEmail(rs.getString("email"));
                f.setLogradouro(rs.getString("logradouro"));
                f.setBairro(rs.getString("bairro"));
                f.setCidade(rs.getString("cidade"));
                f.setEstado(rs.getString("estado"));
                f.setCep(rs.getString("cep"));
                f.setTelefone(rs.getString("telefone"));
                f.setCargoId(rs.getInt("cargo_id"));
                return f;
            }
        }
        return null;
    }

    public List<Funcionario> listarTodos() throws SQLException {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM cadastro_funcionario";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Funcionario f = new Funcionario();
                f.setIdFuncionario(rs.getInt("id_funcionario"));
                f.setNome(rs.getString("nome"));
                f.setSobrenome(rs.getString("sobrenome"));
                f.setCpf(rs.getString("cpf"));
                f.setEmail(rs.getString("email"));
                f.setLogradouro(rs.getString("logradouro"));
                f.setBairro(rs.getString("bairro"));
                f.setCidade(rs.getString("cidade"));
                f.setEstado(rs.getString("estado"));
                f.setCep(rs.getString("cep"));
                f.setTelefone(rs.getString("telefone"));
                f.setCargoId(rs.getInt("cargo_id"));
                lista.add(f);
            }
        }
        return lista;
    }
}
