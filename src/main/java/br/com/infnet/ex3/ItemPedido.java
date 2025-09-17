package br.com.infnet.ex3;

public final class ItemPedido {
    private final String codigoProduto;
    private final int quantidade;
    private final double precoUnitario;

    public ItemPedido(String codigoProduto, int quantidade, double precoUnitario) {
        if (codigoProduto == null || codigoProduto.isBlank()) {
            throw new IllegalArgumentException("Código do produto não pode ser vazio.");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        }
        if (precoUnitario < 0) {
            throw new IllegalArgumentException("Preço unitário não pode ser negativo.");
        }

        this.codigoProduto = codigoProduto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    public String getCodigoProduto() {
        return codigoProduto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public double calcularValorTotal() {
        return quantidade * precoUnitario;
    }

    // "Atualização" que não altera o objeto, cria um novo
    public ItemPedido atualizarQuantidade(int novaQuantidade) {
        return new ItemPedido(this.codigoProduto, novaQuantidade, this.precoUnitario);
    }

}



