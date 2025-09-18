package dao;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional; // Precisa importar o Optional aqui

import model.Cliente;

public class ClienteDAO {

    private List<Cliente> clientes = new ArrayList<>();

    public void salvar(Cliente cliente) {
        clientes.add(cliente);
    }

    public void remover(Cliente cliente) {
        clientes.remove(cliente);
    }

    public Optional<Cliente> buscarPorId(int id) {
        return clientes.stream() // Converte a lista para um fluxo
                       .filter(cliente -> cliente.getId() == id) // Filtra pelo ID
                       .findFirst(); // Pega o primeiro resultado encontrado
    }

    public List<Cliente> listar() {
        return clientes;
    }
}