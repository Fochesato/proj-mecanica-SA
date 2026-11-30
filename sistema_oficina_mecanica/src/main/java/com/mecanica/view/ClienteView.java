package com.mecanica.view;

import java.util.List;
import java.util.Scanner;

import com.mecanica.controller.ClienteController;
import com.mecanica.model.Cliente;

public class ClienteView {
    private final ClienteController controller;
    private final Scanner scanner;

    public ClienteView() {
        this.controller = new ClienteController();
        this.scanner = new Scanner(System.in);
    }

    public void exibirMenu() {

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n========== GERENCIADOR DE CLIENTES ==========");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Listar Clientes");
            System.out.println("3. Atualizar Cliente");
            System.out.println("4. Excluir Cliente");
            System.out.println("5. Buscar Cliente");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1 -> cadastrar();
                    case 2 -> listar();
                    case 3 -> atualizar();
                    case 4 -> excluir();
                    case 5 -> buscarPorId();
                    case 0 -> System.out.println("Saindo do sistema...");
                    default -> System.out.println("Opção inválida! Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite apenas números válidos.");
            } catch (Exception e) {
                System.out.println("Erro na operação: " + e.getMessage());
            }
        }

    }

    public void cadastrar() throws Exception {
        System.out.println("\n--- Cadastrar Cliente ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        controller.cadastrarCliente(nome, telefone);
        System.out.println("✓ cliente cadastrado com sucesso!");

        
    }

    public void listar() throws Exception {
    List<Cliente> clientes = controller.listarClientes();

    System.out.println("\n================ LISTA DE CLIENTES ================");

    if (clientes.isEmpty()) {
        System.out.println("Nenhum cliente cadastrado.");
        return;
    }

    System.out.println("+------+---------------------------+-----------------+");
    System.out.printf("| %-4s | %-25s | %-15s |%n",
            "ID", "Nome", "Telefone");
    System.out.println("+------+---------------------------+-----------------+");

    for (Cliente cliente : clientes) {
        System.out.printf("| %-4d | %-25.25s | %-15.15s |%n",
                cliente.getId_cliente(),
                cliente.getNome(),
                cliente.getTelefone());
    }

    System.out.println("+------+---------------------------+-----------------+");
    System.out.println("Total de clientes: " + clientes.size());
}

    public void atualizar() throws Exception {
        System.out.println("\n--- Atualizar Cliente ---");
        System.out.print("Informe o ID do cliente a atualizar: ");
        int id_cliente = Integer.parseInt(scanner.nextLine());

        Cliente clienteExistente = controller.buscarCliente(id_cliente);
        if (clienteExistente == null) {
            System.out.println("Cliente não encontrado com o ID informado.");
            return;
        }

        System.out.print("Novo Nome (" + clienteExistente.getNome() + "): ");
        String nome = scanner.nextLine();
        if (nome.isBlank())
            nome = clienteExistente.getNome();

        System.out.print("Novo telefone (" + clienteExistente.getTelefone() + "): ");
        String telefone = scanner.nextLine();
        if (telefone.isBlank())
            telefone = clienteExistente.getTelefone();

        boolean sucesso = controller.atualizarCliente(id_cliente, nome, telefone);
        if (sucesso) {
            System.out.println("✓ Cliente atualizado com sucesso!");
        } else {
            System.out.println("Erro ao atualizar o cliente.");
        }
    }

    public void excluir() throws Exception {
        System.out.println("\n--- Excluir Cliente ---");
        System.out.print("Informe o ID do cliente a excluir: ");
        int id_cliente = Integer.parseInt(scanner.nextLine());

        boolean sucesso = controller.deletarCliente(id_cliente);
        if (sucesso) {
            System.out.println("✓ Cliente excluído com sucesso!");
        } else {
            System.out.println("Cliente não encontrado ou erro ao excluir.");
        }
    }

    public void buscarPorId() throws Exception{
        System.out.println("\n --- Procurando cliente por ID ----");
        System.out.println("Informe o ID do cliente para pesquisa");
        int id_cliente = Integer.parseInt(scanner.nextLine());

        Cliente cliente = controller.buscarCliente(id_cliente);

        if(cliente == null){
            System.out.println("Nenhum cliente cadastrado com esse id");
            return;
        }

        System.out.println(cliente);
    }
}
