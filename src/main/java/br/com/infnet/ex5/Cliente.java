package br.com.infnet.ex5;

public class Cliente extends Usuario {
    private final String endereco;

    public Cliente(String nome, String email, String endereco) {
        super(nome, email);
        this.endereco = endereco == null ? "" : endereco;
    }

    public String getEndereco() {
        return endereco;
    }

    @Override
    public String toString() {
        return super.toString().replace("}", ", endereco='" + endereco + "'}");
    }
}
