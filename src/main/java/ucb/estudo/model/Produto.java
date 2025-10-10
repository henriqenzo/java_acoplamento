package ucb.estudo.model;

import java.sql.Timestamp;

public class Produto {

    private int id;
    private String nome;
    private String descricao;
    private double preco;
    private int qtdEstoque;
    private Timestamp dataCadastro;

    public Produto(int id, String nome, String descricao, double preco, int qtdEstoque, Timestamp dataCadastro) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.qtdEstoque = qtdEstoque;
        this.dataCadastro = dataCadastro;
    }

    public String getString() {
        return String.format("%d - %s (R$ %.2f) | qtd estoque: %d", id, nome, preco, qtdEstoque);
    }

    // Getters

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPreco() {
        return preco;
    }

    public int getQtdEstoque() {
        return qtdEstoque;
    }

    public Timestamp getDataCadastro() {
        return dataCadastro;
    }
}
