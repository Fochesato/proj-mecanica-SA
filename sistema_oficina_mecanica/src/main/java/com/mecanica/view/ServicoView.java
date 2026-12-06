package com.mecanica.view;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.mecanica.controller.ServicoController;
import com.mecanica.model.Servico;

public class ServicoView {

    private final ServicoController servicoController;
    private final Scanner scanner;

    public ServicoView(Scanner scanner) {
        this.servicoController = new ServicoController();
        this.scanner = scanner;
    }

    public void exibirMenu() {
        int opcao = -1;

        do {
            System.out.println("\n===== MENU DE SERVIÇOS =====");
            System.out.println("1 - Cadastrar serviço");
            System.out.println("2 - Listar serviços");
            System.out.println("3 - Buscar serviço");
            System.out.println("4 - Atualizar serviço");
            System.out.println("5 - Excluir serviço");
            System.out.println("0 - Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1 -> cadastrarServico();
                    case 2 -> listarServicos();
                    case 3 -> buscarServico();
                    case 4 -> atualizarServico();
                    case 5 -> excluirServico();
                    case 0 -> System.out.println("Voltando ao menu principal...");
                    default -> System.out.println("Opção inválida.");
                }

            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());

            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);
    }


    private void cadastrarServico() throws SQLException {
        System.out.print("Descrição do serviço: ");
        String descricao = scanner.nextLine();

        System.out.print("Preço da mão de obra: ");
        double preco = Double.parseDouble(
            scanner.nextLine().replace(",", ".")
        );

        servicoController.cadastrarServico(descricao, preco);

        System.out.println("Serviço cadastrado com sucesso!");
    }

  
    private void listarServicos() throws SQLException {
        List<Servico> servicos = servicoController.listarServicos();

        if (servicos.isEmpty()) {
            System.out.println("Nenhum serviço cadastrado.");
            return;
        }

        System.out.println("\n===== SERVIÇOS CADASTRADOS =====");

        for (Servico servico : servicos) {
            exibirServico(servico);
        }
    }

  
    private void buscarServico() throws SQLException {
        System.out.print("ID do serviço: ");
        int id = Integer.parseInt(scanner.nextLine());

        Servico servico = servicoController.buscarServico(id);

        if (servico != null) {
            exibirServico(servico);
        } else {
            System.out.println("Serviço não encontrado.");
        }
    }


    private void atualizarServico() throws SQLException {
        System.out.print("ID do serviço: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Nova descrição: ");
        String descricao = scanner.nextLine();

        System.out.print("Novo preço: ");
        double preco = Double.parseDouble(
            scanner.nextLine().replace(",", ".")
        );

        if (servicoController.atualizarServico(id, descricao, preco)) {
            System.out.println("Serviço atualizado com sucesso!");
        } else {
            System.out.println("Serviço não encontrado.");
        }
    }


    private void excluirServico() throws SQLException {
        System.out.print("ID do serviço: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (servicoController.deletarServico(id)) {
            System.out.println("Serviço excluído com sucesso!");
        } else {
            System.out.println("Serviço não encontrado.");
        }
    }


    private void exibirServico(Servico servico) {
        System.out.println("--------------------------------");
        System.out.println("ID: " + servico.getId_servico());
        System.out.println("Descrição: " + servico.getDescricao());
        System.out.printf("Mão de obra: R$ %.2f%n", servico.getPreco());
        System.out.println("--------------------------------");
    }
}