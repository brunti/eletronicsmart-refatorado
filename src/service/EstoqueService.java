package service;

import dao.EstoqueDAO;
import model.Estoque;
import java.sql.SQLException;
import java.util.List;

public class EstoqueService {
    private final EstoqueDAO estoqueDAO;

    
    public EstoqueService(EstoqueDAO estoqueDAO) {
        this.estoqueDAO = estoqueDAO;
    }

    
    public EstoqueService() {
        this.estoqueDAO = new EstoqueDAO();
    }

    public boolean atualizarEstoque(int idProduto, int novaQuantidade) throws SQLException {
        if (novaQuantidade < 0) {
            throw new IllegalArgumentException("Quantidade inválida");
        }
        return estoqueDAO.atualizarQuantidade(idProduto, novaQuantidade);
    }

    public Estoque buscarPorId(int id) throws SQLException {
        return estoqueDAO.buscarPorId(id);
    }

    public List<Estoque> listarTodos() throws SQLException {
        return estoqueDAO.listarTodos();
    }
}
