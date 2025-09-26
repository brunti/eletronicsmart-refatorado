package service;

import dao.ClienteDAO;
import model.Cliente;
import java.sql.SQLException;
import java.util.List;

public class ClienteService {
    private final ClienteDAO clienteDAO;

    // Construtor para injeção (bom para testes unitários)
    public ClienteService(ClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    // Construtor padrão (usado nas Views)
    public ClienteService() {
        this.clienteDAO = new ClienteDAO();
    }

    public boolean cadastrarCliente(Cliente cliente) throws SQLException {
        if (cliente.getNome() == null || cliente.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }
        if (cliente.getCpf() == null || cliente.getCpf().length() != 11) {
            throw new IllegalArgumentException("CPF inválido (11 dígitos).");
        }
        return clienteDAO.inserir(cliente);
    }

    public boolean atualizarCliente(Cliente cliente) throws SQLException {
        if (cliente.getIdCliente() <= 0) {
            throw new IllegalArgumentException("ID inválido para atualização.");
        }
        return clienteDAO.atualizar(cliente);
    }

    public boolean excluirCliente(int id) throws SQLException {
        return clienteDAO.deletar(id);
    }

    public Cliente buscarPorId(int id) throws SQLException {
        return clienteDAO.buscarPorId(id);
    }

    public List<Cliente> listarClientes() throws SQLException {
        return clienteDAO.listarTodos();
    }
    
    public boolean validarCPF(String cpf) {
    return cpf != null && cpf.matches("\\d{11}");
}

}
