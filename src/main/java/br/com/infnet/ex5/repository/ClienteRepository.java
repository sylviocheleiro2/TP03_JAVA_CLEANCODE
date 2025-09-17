package br.com.infnet.ex5.repository;

import br.com.infnet.ex5.Cliente;

public interface ClienteRepository {
    void salvar(Cliente cliente);
    Cliente buscarPorId(String id);
}
