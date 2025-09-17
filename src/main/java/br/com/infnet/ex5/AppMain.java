package br.com.infnet.ex5;

import br.com.infnet.ex5.repository.ClienteRepository;
import br.com.infnet.ex5.repository.ClienteRepositoryMemoria;

public class AppMain {
    public static void main(String[] args) {

        ClienteRepository repo = new ClienteRepositoryMemoria();

        ClienteService service = new ClienteService(repo);

        Cliente cliente = new Cliente("João Silva", "joao@example.com", "Rua A, 100");
        service.registrarCliente(cliente);

        Cliente buscado = service.buscarPorId(cliente.getId());
        System.out.println("Cliente buscado: " + buscado);
    }
}
