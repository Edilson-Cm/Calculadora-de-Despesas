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
            scanner.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 1:
                    // 1. A Recepcionista faz as perguntas com o Scanner
                    System.out.print("Digite a descrição da despesa (ex: Conta de Luz): ");
                    String desc = scanner.nextLine();

                    System.out.print("Digite o valor: R$ ");
                    double valor = scanner.nextDouble();
                    scanner.nextLine(); // Limpa o buffer de novo porque leu um número!

                    System.out.print("Digite a categoria (ex: Moradia): ");
                    String cat = scanner.nextLine();

                    // 2. Ela preenche o papel (Cria o objeto Despesa)
                    Despesa novaDespesa = new Despesa(desc, valor, cat);

                    // 3. Ela entrega o papel para o Armário guardar (Chama o Gerenciador)
                    meuGerenciador.adicionarDespesa(novaDespesa);
                    break;

                case 2:
                    // Aqui a Recepcionista só pede pro Armário mostrar o que tem dentro
                    meuGerenciador.listarDespesas();
                    break;

                case 3:
                    // Chamamos o método do gerenciador que calcula e já imprimimos na tela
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
