package br.com.infnet.ex3;

public class App 
{
    public static void main( String[] args )
    {
        ItemPedido item1 = new ItemPedido("SKU123", 2, 50.0);
        ItemPedido item2 = item1.atualizarQuantidade(5);

    }
}
