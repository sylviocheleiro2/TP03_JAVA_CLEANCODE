package br.com.infnet.ex2;

public final class Produto {
    private final String nome;
    private final double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public Produto comPreco(double novoPreco) {
        return new Produto(nome, novoPreco);
    }
}
