package service;

import java.sql.SQLException;
import model.Produto;
import org.junit.Test;
import static org.junit.Assert.*;

public class ProdutoServiceTest {

    @Test
    public void testCadastrarProdutoValido() throws SQLException {
        ProdutoService service = new ProdutoService();
        Produto produto = new Produto();
        produto.setNome("Notebook");
        produto.setDescricao("Notebook Gamer");
        produto.setFabricante("Dell");
        produto.setEstoqueId(1); // estoque válido
        produto.setQuantidade("10");

        boolean resultado = service.cadastrarProduto(produto);
        assertTrue(resultado); // deve cadastrar corretamente
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCadastrarProdutoEstoqueInvalido() throws SQLException {
        ProdutoService service = new ProdutoService();
        Produto produto = new Produto();
        produto.setNome("Produto Inválido");
        produto.setDescricao("Teste");
        produto.setFabricante("Fabricante");
        produto.setEstoqueId(-1); // estoque inválido
        produto.setQuantidade("10");

        // Aqui deve lançar IllegalArgumentException
        service.cadastrarProduto(produto);
    }
}
