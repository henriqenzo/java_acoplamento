package ucb.estudo.dao;

import ucb.estudo.model.Produto;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    private Connection connection;

    public ProdutoDAO(Connection connection) {
        this.connection = connection;
    }

    public List<Produto> listarProdutos() {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT * FROM Produto";

        try (Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {

            while (result.next()) {
                Produto p = new Produto(
                        result.getInt("id"),
                        result.getString("nome"),
                        result.getString("descricao"),
                        result.getDouble("preco"),
                        result.getInt("qtd_estoque"),
                        result.getTimestamp("data_cadastro")
                );
                produtos.add(p);
            }

        } catch (Exception e) {
            System.out.println("Erro ao listar produtos: " + e.getMessage());
        }

        return produtos;
    }

}
