import java.util.Scanner;

import service.ClienteService;

public class Main {
    public static void main(String[] args) {
        /*
        // Bloco de segurança pode ser ativado depois
        Scanner sc = new Scanner(System.in);
        Seguranca seguranca = new Seguranca();
        System.out.print("Usuário: ");
        String usuario = sc.nextLine();
        System.out.print("Senha: ");
        String senha = sc.nextLine();

        if (!seguranca.autenticar(usuario, senha)) {
            System.out.println("Acesso negado!");
            return;
        }
        */

        System.out.println("--- Sistema de Cadastro de Clientes ---");
        ClienteService service = new ClienteService();

        // Cadastrando clientes
        service.cadastrarCliente(1, "Maria");
        service.cadastrarCliente(2, "João");
        service.cadastrarCliente(1, "Maria (Tentativa Duplicada)"); // Testando a validação

        System.out.println("\n--- Clientes Cadastrados ---");
        
        // CORREÇÃO: Faltava ); no final da linha
        service.listarClientes().forEach(c ->
            System.out.println("ID: " + c.getId() + " - Nome: " + c.getNome())
        );

        System.out.println("\n--- Removendo Cliente ---");
        service.removerCliente(2); // Remove o João
        service.removerCliente(99); // Tenta remover um cliente que não existe

        System.out.println("\n--- Lista Final de Clientes ---");
        service.listarClientes().forEach(c ->
            System.out.println("ID: " + c.getId() + " - Nome: " + c.getNome())
        );
    }
}