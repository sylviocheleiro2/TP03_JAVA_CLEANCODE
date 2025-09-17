package br.com.infnet.ex5.repository;

import br.com.infnet.ex5.Cliente;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ClienteRepositoryMemoria implements ClienteRepository {
    private final Map<String, Cliente> storage = new ConcurrentHashMap<>();

    @Override
    public void salvar(Cliente cliente) {
        storage.put(cliente.getId(), cliente);
        System.out.println("[MemoriaRepo] Cliente salvo: " + cliente.getId());
    }

    @Override
    public Cliente buscarPorId(String id) {
        return storage.get(id);
    }
}
