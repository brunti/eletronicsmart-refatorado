package service;

import dao.FuncionarioDAO;
import model.Funcionario;
import java.sql.SQLException;
import java.util.List;

public class FuncionarioService {
    private final FuncionarioDAO funcionarioDAO;

    // Construtor para injeção (bom para testes unitários)
    public FuncionarioService(FuncionarioDAO funcionarioDAO) {
        this.funcionarioDAO = funcionarioDAO;
    }

    // Construtor padrão (usado nas Views)
    public FuncionarioService() {
        this.funcionarioDAO = new FuncionarioDAO();
    }

    public boolean cadastrarFuncionario(Funcionario funcionario) throws SQLException {
        if (funcionario.getNome() == null || funcionario.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome do funcionário é obrigatório.");
        }
        if (funcionario.getCpf() == null || funcionario.getCpf().length() != 11) {
            throw new IllegalArgumentException("CPF inválido (11 dígitos).");
        }
        if (funcionario.getCargoId() <= 0) {
            throw new IllegalArgumentException("ID do cargo inválido.");
        }
        return funcionarioDAO.inserir(funcionario);
    }

    public boolean atualizarFuncionario(Funcionario funcionario) throws SQLException {
        if (funcionario.getIdFuncionario() <= 0) {
            throw new IllegalArgumentException("ID inválido para atualização.");
        }
        return funcionarioDAO.atualizar(funcionario);
    }

    public boolean excluirFuncionario(int id) throws SQLException {
        return funcionarioDAO.deletar(id);
    }

    public Funcionario buscarPorId(int id) throws SQLException {
        return funcionarioDAO.buscarPorId(id);
    }

    public List<Funcionario> listarFuncionarios() throws SQLException {
        return funcionarioDAO.listarTodos();
    }
}
