package com.mecanica.view;

import java.util.List;
import java.util.Scanner;

import com.mecanica.controller.OrdemServicoController;
import com.mecanica.model.OrdemServico;

public class OrdemServicoView {

    private final OrdemServicoController controller;
    private final Scanner scanner;

    public OrdemServicoView(Scanner scanner) {
        this.controller = new OrdemServicoController();
        this.scanner = scanner;
    }

    public void exibirMenu() {

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n========== GERENCIADOR DE ORDENS DE SERVIÇO ==========");
            System.out.println("1. Cadastrar Ordem de Serviço");
            System.out.println("2. Listar Ordens de Serviço");
            System.out.println("3. Atualizar Ordem de Serviço");
            System.out.println("4. Excluir Ordem de Serviço");
            System.out.println("5. Buscar Ordem de Serviço");
            System.out.println("6. Alterar Status");
            System.out.println("7. Finalizar Ordem de Serviço");
            System.out.println("8. Emitir Ordem de Serviço");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1 -> cadastrar();
                    case 2 -> listar();
                    case 3 -> atualizar();
                    case 4 -> excluir();
                    case 5 -> buscarPorId();
                    case 6 -> alterarStatus();
                    case 7 -> finalizar();
                    case 8 -> emitirOrdemServico();
                    case 0 -> System.out.println("Voltando ao menu principal...");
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
        System.out.println("\n--- Cadastrar Ordem de Serviço ---");

        System.out.print("ID do veículo: ");
        int id_veiculo = Integer.parseInt(scanner.nextLine());

        System.out.print("ID do serviço: ");
        int id_servico = Integer.parseInt(scanner.nextLine());

        controller.cadastrarOrdemServico(id_veiculo, id_servico);

        System.out.println("✓ Ordem de Serviço cadastrada com sucesso!");
        System.out.println("Status inicial: Em Análise");
    }

    public void listar() throws Exception {
        List<OrdemServico> ordens = controller.listarOrdensServico();

        System.out.println("\n========== LISTA DE ORDENS DE SERVIÇO ==========");

        if (ordens.isEmpty()) {
            System.out.println("Nenhuma Ordem de Serviço cadastrada.");
            return;
        }

        ordens.forEach(System.out::println);

        System.out.println("------------------------------------------------");
        System.out.println("Total de Ordens de Serviço: " + ordens.size());
    }

    public void atualizar() throws Exception {
        System.out.println("\n--- Atualizar Ordem de Serviço ---");

        System.out.print("Informe o ID da OS: ");
        int id_os = Integer.parseInt(scanner.nextLine());

        OrdemServico osExistente = controller.buscarOrdemServico(id_os);

        if (osExistente == null) {
            System.out.println("Ordem de Serviço não encontrada.");
            return;
        }

        System.out.print("Novo ID do veículo (" 
                + osExistente.getId_veiculo() + "): ");

        String entradaVeiculo = scanner.nextLine();

        int id_veiculo = entradaVeiculo.isBlank()
                ? osExistente.getId_veiculo()
                : Integer.parseInt(entradaVeiculo);

        System.out.print("Novo ID do serviço (" 
                + osExistente.getId_servico() + "): ");

        String entradaServico = scanner.nextLine();

        int id_servico = entradaServico.isBlank()
                ? osExistente.getId_servico()
                : Integer.parseInt(entradaServico);

        System.out.print("Novo valor total (R$ " 
                + osExistente.getValor_total() + "): ");

        String entradaValor = scanner.nextLine();

        double valor_total = entradaValor.isBlank()
                ? osExistente.getValor_total()
                : Double.parseDouble(entradaValor.replace(",", "."));

        String status = osExistente.getStatus();

        boolean sucesso = controller.atualizarOrdemServico(
                id_os,
                id_veiculo,
                id_servico,
                valor_total,
                status
        );

        if (sucesso) {
            System.out.println("✓ Ordem de Serviço atualizada com sucesso!");
        } else {
            System.out.println("Erro ao atualizar a Ordem de Serviço.");
        }
    }

    
    public void excluir() throws Exception {
        System.out.println("\n--- Excluir Ordem de Serviço ---");

        System.out.print("Informe o ID da OS: ");
        int id_os = Integer.parseInt(scanner.nextLine());

        boolean sucesso = controller.deletarOrdemServico(id_os);

        if (sucesso) {
            System.out.println("✓ Ordem de Serviço excluída com sucesso!");
        } else {
            System.out.println("Ordem de Serviço não encontrada.");
        }
    }

    
    public void buscarPorId() throws Exception {
        System.out.println("\n--- Buscar Ordem de Serviço ---");

        System.out.print("Informe o ID da OS: ");
        int id_os = Integer.parseInt(scanner.nextLine());

        OrdemServico os = controller.buscarOrdemServico(id_os);

        if (os == null) {
            System.out.println("Ordem de Serviço não encontrada.");
            return;
        }

        System.out.println(os);
    }

    public void alterarStatus() throws Exception {
        System.out.println("\n--- Alterar Status da Ordem de Serviço ---");

        System.out.print("Informe o ID da OS: ");
        int id_os = Integer.parseInt(scanner.nextLine());

        System.out.println("1. Em Análise");
        System.out.println("2. Em Execução");
        System.out.println("3. Concluída");

        System.out.print("Escolha o novo status: ");
        int opcao = Integer.parseInt(scanner.nextLine());

        String status;

        switch (opcao) {
            case 1 -> status = "Em Análise";
            case 2 -> status = "Em Execução";
            case 3 -> status = "Concluída";

            default -> {
                System.out.println("Status inválido.");
                return;
            }
        }

        boolean sucesso = controller.atualizarStatus(id_os, status);

        if (sucesso) {
            System.out.println("✓ Status atualizado com sucesso!");
        } else {
            System.out.println("Ordem de Serviço não encontrada.");
        }
    }

    public void finalizar() throws Exception {
        System.out.println("\n--- Finalizar Ordem de Serviço ---");

        System.out.print("Informe o ID da OS: ");
        int id_os = Integer.parseInt(scanner.nextLine());

        boolean sucesso = controller.finalizarOrdemServico(id_os);

        if (sucesso) {
            System.out.println("✓ Ordem de Serviço finalizada com sucesso!");
        } else {
            System.out.println("Ordem de Serviço não encontrada.");
        }
    }

    
    public void emitirOrdemServico() throws Exception {
        System.out.println("\n--- Emitir Ordem de Serviço ---");

        System.out.print("Informe o ID da OS: ");
        int id_os = Integer.parseInt(scanner.nextLine());

        OrdemServico os = controller.buscarOrdemServico(id_os);

        if (os == null) {
            System.out.println("Ordem de Serviço não encontrada.");
            return;
        }

        System.out.println("\n========================================");
        System.out.println("           OFICINA MECÂNICA");
        System.out.println("           ORDEM DE SERVIÇO");
        System.out.println("========================================");
        System.out.println("Número da OS: " + os.getId_os());
        System.out.println("ID do veículo: " + os.getId_veiculo());
        System.out.println("ID do serviço: " + os.getId_servico());
        System.out.println("Data de abertura: " + os.getData_abertura());
        System.out.printf("Valor total: R$ %.2f%n", os.getValor_total());
        System.out.println("Status: " + os.getStatus());
        System.out.println("========================================");
        System.out.println("\nAssinatura: ____________________________");
    }
}