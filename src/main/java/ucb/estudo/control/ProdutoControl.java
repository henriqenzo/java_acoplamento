package ucb.estudo.control;

import ucb.estudo.dao.ConexaoBD;
import ucb.estudo.dao.ProdutoDAO;
import ucb.estudo.model.Produto;

import java.sql.Connection;
import java.util.List;

public class ProdutoControl {

    private ProdutoDAO produtoDAO;

    public ProdutoControl(Connection connection) {
        this.produtoDAO = new ProdutoDAO(connection);
    }

    public void listarProdutos() {
        System.out.println("\n--- Listando todos os produtos cadastrados no banco ---");
        List<Produto> produtos = produtoDAO.listarProdutos();
        for (Produto produto : produtos) {
            System.out.println(produto.getString());
        }
    }

}
