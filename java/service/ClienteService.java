package service;
import java.util.List;
import java.util.Optional;

import dao.ClienteDAO;
import model.Cliente;

public class ClienteService {

    private ClienteDAO dao = new ClienteDAO();

    public void cadastrarCliente(int id, String nome) {
        // 1. Verifica se um cliente com este ID já existe
        Optional<Cliente> clienteExistente = this.buscarClientePorId(id);
    
        // 2. Se o cliente já existir, impede o cadastro
        if (clienteExistente.isPresent()) {
            System.out.println("Erro: Cliente com ID " + id + " já existe. Cadastro cancelado.");
            return;
        }
    
        // 3. Se não existir, cria e salva o novo cliente
        Cliente novoCliente = new Cliente(id, nome);
        dao.salvar(novoCliente);
        System.out.println("Cliente '" + nome + "' cadastrado com sucesso!");
    }

    public void removerCliente(int id) {
        // Para remover, o DAO precisa de um objeto Cliente para comparar (usando .equals())
        Optional<Cliente> clienteParaRemover = dao.buscarPorId(id);

        if (clienteParaRemover.isPresent()) {
            dao.remover(clienteParaRemover.get());
            System.out.println("Cliente com ID " + id + " removido.");
        } else {
            System.out.println("Erro: Não foi possível remover. Cliente com ID " + id + " não encontrado.");
        }
    }

    public Optional<Cliente> buscarClientePorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<Cliente> listarClientes() {
        return dao.listar();
    }
}