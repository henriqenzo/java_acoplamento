package ucb.estudo.view;

import ucb.estudo.control.ProdutoControl;
import ucb.estudo.dao.ConexaoBD;
import ucb.estudo.dao.ConexaoMySQL;

import java.sql.Connection;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ConexaoBD conexaoBD = new ConexaoMySQL();

        try (Connection connection = conexaoBD.obterConexao()) {
            ProdutoControl control = new ProdutoControl(connection);

            int opcao;
            do {
                System.out.println("\n=== MENU ===");
                System.out.println("1 - Listar produtos");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");
                opcao = scanner.nextInt();

                switch (opcao) {
                    case 1:
                        control.listarProdutos();
                        break;
                    case 0:
                        System.out.println("Saindo...");
                        conexaoBD.fecharConexao(connection);
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } while (opcao != 0);
        } catch (Exception e) {
            System.out.println("Erro ao conectar o banco de dados: " + e.getMessage());
        }
    }
}
