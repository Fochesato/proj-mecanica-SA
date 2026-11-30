package com.mecanica.view;

import java.util.List;
import java.util.Scanner;

import com.mecanica.controller.VeiculoController;
import com.mecanica.model.Veiculo;
import com.mecanica.controller.ClienteController;
import com.mecanica.model.Cliente;

public class VeiculoView {
    private final VeiculoController controller;
    private final Scanner scanner;

    public VeiculoView() {
        this.controller = new VeiculoController();
        this.scanner = new Scanner(System.in);
    }

    public void exibirMenu() {

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n========== GERENCIADOR DE VEÍCULOS ==========");
            System.out.println("1. Cadastrar Veículo");
            System.out.println("2. Listar Veículos");
            System.out.println("3. Atualizar Veículo");
            System.out.println("4. Excluir Veículo");
            System.out.println("5. Buscar Veículo");
            System.out.println("6. Buscar Veículo por Placa");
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
                    case 6 -> buscarPorPlaca();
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
        System.out.println("\n--- Cadastrar Veículo ---");

        System.out.print("Placa: ");
        String placa = scanner.nextLine();

        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();

        System.out.print("Ano: ");
        int ano = Integer.parseInt(scanner.nextLine());

        System.out.print("ID do Cliente: ");
        int id_cliente = Integer.parseInt(scanner.nextLine());

        controller.cadastrarVeiculo(placa, modelo, ano, id_cliente);

        System.out.println("✓ Veículo cadastrado com sucesso!");
    }

    public void listar() throws Exception {
        List<Veiculo> veiculos = controller.listarVeiculos();

        System.out.println("\n================ LISTA DE VEÍCULOS ================");

        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado.");
            return;
        } else {
            veiculos.forEach(System.out::println);
        }

        System.out.println("==================================================");
        System.out.println("Total de veículos: " + veiculos.size());
    }

    public void atualizar() throws Exception {
        System.out.println("\n--- Atualizar Veículo ---");

        System.out.print("Informe o ID do veículo a atualizar: ");
        int id_veiculo = Integer.parseInt(scanner.nextLine());

        Veiculo veiculoExistente = controller.buscarVeiculo(id_veiculo);

        if (veiculoExistente == null) {
            System.out.println("Veículo não encontrado.");
            return;
        }

        System.out.print("Nova Placa (" + veiculoExistente.getPlaca() + "): ");
        String placa = scanner.nextLine();

        if (placa.isBlank())
            placa = veiculoExistente.getPlaca();

        System.out.print("Novo Modelo (" + veiculoExistente.getModelo() + "): ");
        String modelo = scanner.nextLine();

        if (modelo.isBlank())
            modelo = veiculoExistente.getModelo();

        System.out.print("Novo Ano (" + veiculoExistente.getAno() + "): ");
        String ano = scanner.nextLine();

        if (ano.isBlank())
            ano = String.valueOf(veiculoExistente.getAno());

        System.out.print("Novo ID do Cliente (" + veiculoExistente.getId_cliente() + "): ");
        String id_cliente = scanner.nextLine();

        if (id_cliente.isBlank())
            id_cliente = String.valueOf(veiculoExistente.getId_cliente());

        boolean sucesso = controller.atualizarVeiculo(
                id_veiculo,
                placa,
                modelo,
                Integer.parseInt(ano),
                Integer.parseInt(id_cliente));

        if (sucesso) {
            System.out.println("✓ Veículo atualizado com sucesso!");
        } else {
            System.out.println("Erro ao atualizar o veículo.");
        }
    }

    public void excluir() throws Exception {
        System.out.println("\n--- Excluir Veículo ---");
        System.out.print("Informe o ID do veículo a excluir: ");
        int id_veiculo = Integer.parseInt(scanner.nextLine());

        boolean sucesso = controller.deletarVeiculo(id_veiculo);
        if (sucesso) {
            System.out.println("✓ Veículo excluído com sucesso!");
        } else {
            System.out.println("Veículo não encontrado ou erro ao excluir.");
        }
    }

    public void buscarPorId() throws Exception {
        System.out.println("\n --- Procurando veículo por ID ----");
        System.out.println("Informe o ID do veículo para pesquisa");
        int id_veiculo = Integer.parseInt(scanner.nextLine());

        Veiculo veiculo = controller.buscarVeiculo(id_veiculo);

        if (veiculo == null) {
            System.out.println("Nenhum veículo cadastrado com esse id");
            return;
        }

        System.out.println(veiculo);
    }

    public void buscarPorPlaca() throws Exception {
        System.out.println("\n --- Procurando veículo por Placa ----");
        System.out.println("Informe a placa do veículo para pesquisa");
        String placa = scanner.nextLine();

        Veiculo veiculo = controller.buscarVeiculoPorPlaca(placa);

        if (veiculo == null) {
            System.out.println("Nenhum veículo cadastrado com essa placa");
            return;
        }

        System.out.println(veiculo);
    }
}