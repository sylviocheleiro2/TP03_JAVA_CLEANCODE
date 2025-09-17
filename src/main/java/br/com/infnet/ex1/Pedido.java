package br.com.infnet.ex1;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public final class Pedido {

    private final String id;
    private final LocalDateTime dataCriacao;
    private final StatusPedido status;
    private final List<ItemPedido> itens;

    public Pedido(List<ItemPedido> itens) {
        this.id = UUID.randomUUID().toString();
        this.dataCriacao = LocalDateTime.now();
        this.status = StatusPedido.ABERTO;
        this.itens = Collections.unmodifiableList(itens);
    }

    private Pedido(String id, LocalDateTime dataCriacao, StatusPedido status, List<ItemPedido> itens) {
        this.id = id;
        this.dataCriacao = dataCriacao;
        this.status = status;
        this.itens = Collections.unmodifiableList(itens);
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    // Exemplo de "mudança" sem alterar o objeto atual
    public Pedido atualizarStatus(StatusPedido novoStatus) {
        return new Pedido(this.id, this.dataCriacao, novoStatus, this.itens);
    }
}

