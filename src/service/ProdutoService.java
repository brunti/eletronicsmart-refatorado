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

   public boolean cadastrarProduto(Produto produto) {
    if (produto.getEstoqueId() <= 0) {
        throw new IllegalArgumentException("ID do Estoque inválido!");
    }
    if (produto.getNome() == null || produto.getNome().isEmpty()) {
        throw new IllegalArgumentException("Nome do produto não pode ser vazio!");
    }

    try {
        return produtoDAO.inserir(produto); // aqui usamos o método que já existe
    } catch (Exception e) {
        return false;
                          }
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
