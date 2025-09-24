package service;

import dao.ProdutoDAO;
import model.Produto;
import java.sql.SQLException;
import java.util.List;

public class ProdutoService {
    private final ProdutoDAO produtoDAO;

    public ProdutoService() {
        this.produtoDAO = new ProdutoDAO();
    }

    public boolean cadastrarProduto(Produto produto) throws SQLException {
        if (produto.getNome() == null || produto.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório.");
        }
        return produtoDAO.inserir(produto);
    }

    public boolean atualizarProduto(Produto produto) throws SQLException {
        if (produto.getIdProduto() <= 0) {
            throw new IllegalArgumentException("ID inválido para atualizar produto.");
        }
        return produtoDAO.atualizar(produto);
    }

    public boolean deletarProduto(int idProduto) throws SQLException {
        return produtoDAO.deletar(idProduto);
    }

    public Produto buscarProdutoPorId(int idProduto) throws SQLException {
        return produtoDAO.buscarPorId(idProduto);
    }

    public List<Produto> listarProdutos() throws SQLException {
        return produtoDAO.listarTodos();
    }

    public List<Produto> listarEstoque() throws SQLException {
        return produtoDAO.listarEstoque();
    }
}
