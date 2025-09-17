package br.com.infnet.ex2;

public class Ajuste
{
    public Produto aplicarDesconto(Produto produto, double desconto)
    {
        double novoPreco = Math.max(0.0, produto.getPreco() - desconto);
        return produto.comPreco(novoPreco); // cria novo objeto, não altera o antigo
    }
}