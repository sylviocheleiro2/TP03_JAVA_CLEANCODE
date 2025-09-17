package br.com.infnet.ex4;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public final class RegistroFinanceiro
{
    private final UUID id;
    private final BigDecimal valor;
    private final int quantidade;
    private final LocalDateTime criadoEm;
    private final LocalDateTime atualizadoEm;
    private final StatusRegistro status;

    public RegistroFinanceiro(BigDecimal valor, int quantidade, StatusRegistro status) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor não pode ser nulo ou negativo.");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        }

        this.id = UUID.randomUUID();
        this.valor = valor;
        this.quantidade = quantidade;
        this.criadoEm = LocalDateTime.now();
        this.atualizadoEm = LocalDateTime.now();
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public LocalDateTime getAtualizadoEm() {
        return atualizadoEm;
    }

    public StatusRegistro getStatus() {
        return status;
    }
}
