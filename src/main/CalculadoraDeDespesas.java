package main;

import bean.Despesa;
import bean.Gerenciador;

import java.util.Scanner;

public class CalculadoraDeDespesas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Gerenciador meuGerenciador = new Gerenciador();

        int opcao = 0;
        
        while (opcao != 4) {
            System.out.println("\n--- GERENCIADOR DE DESPESAS ---");
            System.out.println("1. Adicionar Despesa");
            System.out.println("2. Listar Despesas");
            System.out.println("3. Ver Total Acumulado");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite a descrição da despesa (ex: Conta de Luz): ");
                    String desc = scanner.nextLine();

                    System.out.print("Digite o valor: R$ ");
                    double valor = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Digite a categoria (ex: Moradia): ");
                    String cat = scanner.nextLine();

                    Despesa novaDespesa = new Despesa(desc, valor, cat);
                    meuGerenciador.adicionarDespesa(novaDespesa);
                    break;

                case 2:
                    meuGerenciador.listarDespesas();
                    break;

                case 3:
                    double totalGasto = meuGerenciador.calcularTotal();
                    System.out.printf("Total acumulado de despesas: R$ %.2f\n", totalGasto);
                    break;

                case 4:
                    System.out.println("Saindo do sistema... Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida! Digite um número de 1 a 4.");
                    break;
            }
        }
    }
}
