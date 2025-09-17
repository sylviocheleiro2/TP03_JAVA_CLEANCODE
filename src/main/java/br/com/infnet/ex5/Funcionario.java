package br.com.infnet.ex5;

public class Funcionario extends Usuario {
    private final String cargo;

    public Funcionario(String nome, String email, String cargo) {
        super(nome, email);
        this.cargo = cargo == null ? "" : cargo;
    }

    public String getCargo() {
        return cargo;
    }

    @Override
    public String toString() {
        return super.toString().replace("}", ", cargo='" + cargo + "'}");
    }
}
