package com.mecanica;

import java.util.Scanner;

import com.mecanica.view.ClienteView;
import com.mecanica.view.OrdemServicoView;
import com.mecanica.view.ServicoView;
import com.mecanica.view.VeiculoView;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ClienteView clienteView = new ClienteView(scanner);
        VeiculoView veiculoView = new VeiculoView(scanner);
        ServicoView servicoView = new ServicoView(scanner);
        OrdemServicoView ordemServicoView = new OrdemServicoView(scanner);

        int opcao = -1;

        while (opcao != 0) {

            exibirMenuPrincipal();

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {

                    // Gerenciamento de clientes
                    case 1 -> clienteView.exibirMenu();

                    // Gerenciamento de veículos
                    case 2 -> veiculoView.exibirMenu();

                    // Gerenciamento de serviços
                    case 3 -> servicoView.exibirMenu();

                    // Gerenciamento de ordens de serviço
                    case 4 -> ordemServicoView.exibirMenu();

                    // Encerrar sistema
                    case 0 -> {
                        System.out.println("\n==========================================");
                        System.out.println("       SISTEMA ENCERRADO COM SUCESSO       ");
                        System.out.println("         Obrigado por utilizar!            ");
                        System.out.println("==========================================");
                    }

                    default -> System.out.println(
                        "Opção inválida! Tente novamente."
                    );
                }

            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite apenas números válidos.");

            } catch (Exception e) {
                System.out.println("Erro na operação: " + e.getMessage());
            }
        }

        scanner.close();
    }

    // Exibição do menu principal
    private static void exibirMenuPrincipal() {

        System.out.println("\n==========================================");
        System.out.println("         SISTEMA DE OFICINA MECÂNICA       ");
        System.out.println("==========================================");
        System.out.println("                 MENU PRINCIPAL           ");
        System.out.println("------------------------------------------");
        System.out.println("  1. Gerenciar Clientes");
        System.out.println("  2. Gerenciar Veículos");
        System.out.println("  3. Gerenciar Serviços");
        System.out.println("  4. Gerenciar Ordens de Serviço");
        System.out.println("------------------------------------------");
        System.out.println("  0. Encerrar Sistema");
        System.out.println("==========================================");
        System.out.print("Escolha uma opção: ");
    }
}