package service;

import dao.VendaDAO;
import model.Venda;
import java.sql.SQLException;
import java.util.List;

public class VendaService {
    private final VendaDAO vendaDAO;

    public VendaService(VendaDAO vendaDAO) {
        this.vendaDAO = vendaDAO;
    }

    public boolean registrarVenda(Venda venda) throws SQLException {
        // Regras de negócio: valor total não pode ser negativo
        if (venda.getValorTotal() == null || venda.getValorTotal().doubleValue() < 0) {
            throw new IllegalArgumentException("Valor inválido");
        }
        return vendaDAO.inserir(venda);
    }

    public Venda buscarPorId(int id) throws SQLException {
        return vendaDAO.buscarPorId(id);
    }

    public List<Venda> listarTodas() throws SQLException {
        return vendaDAO.listarTodos();
    }

    public boolean excluirVenda(int id) throws SQLException {
        return vendaDAO.deletar(id);
    }
}
