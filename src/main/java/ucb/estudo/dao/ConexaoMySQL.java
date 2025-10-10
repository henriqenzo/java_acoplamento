package ucb.estudo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoMySQL implements ConexaoBD {
    private static final String URL = "jdbc:mysql://localhost:3306/ecommerce_java";
    private static final String usuario = "root";
    private static final String senha = "Wxgaf4k3";

    @Override
    public Connection obterConexao() throws Exception {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conexao = DriverManager.getConnection(URL, usuario, senha);
            System.out.println("Conexão com banco efetuada com sucesso!");
            return conexao;
        } catch(ClassNotFoundException e) {
            throw new Exception("Driver JDBC do MySQL não encontrado... " + e.getMessage());
        } catch(Exception e) {
            throw new Exception("Erro ao conectar o banco de dados: " + e.getMessage());
        }
    }

    @Override
    public void fecharConexao(Connection conexao) {
        if (conexao != null) {
            try {
                if (!conexao.isClosed()) {
                    conexao.close();
                    System.out.println("Conexão com banco fechada com sucesso!");
                }
            } catch (Exception e) {
                System.err.println("Erro ao fechar a conexão com o banco de dados: " + e.getMessage());
            }
        }
    }
}
