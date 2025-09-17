package br.com.infnet.ex5;

import br.com.infnet.ex5.repository.ClienteRepository;

import java.util.Objects;

public class ClienteService {
    private final ClienteRepository repository;

    // Injeção via construtor: a dependência é recebida de fora.
    public ClienteService(ClienteRepository repository) {
        this.repository = Objects.requireNonNull(repository, "repository não pode ser null");
    }

    public void registrarCliente(Cliente cliente) {
        // Regras de negócio simples podem ficar aqui
        if (cliente == null) throw new IllegalArgumentException("Cliente não pode ser null");
        repository.salvar(cliente);
    }

    public Cliente buscarPorId(String id) {
        return repository.buscarPorId(id);
    }
}
