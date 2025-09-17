package br.com.infnet.ex5;

import java.util.Objects;
import java.util.UUID;

public abstract class Usuario {
    private final String id;
    private final String nome;
    private final String email;

    protected Usuario(String nome, String email) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome obrigatório");
        if (email == null || email.isBlank()) throw new IllegalArgumentException("Email obrigatório");
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id=" + id + ", nome='" + nome + "', email='" + email + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario)) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(id, usuario.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
