package bean;

import java.util.ArrayList;

public class Gerenciador {
    // 1. Declaramos o atributo da lista.
    // Lemos assim: "Uma Lista que guarda objetos do tipo Despesa, chamada listaDeDespesas"
    private ArrayList<Despesa> listaDeDespesas;

    // 2. O Construtor
    public Gerenciador() {
        // Quando o Gerenciador nascer, ele simplesmente cria a lista VAZIA.
        // Ela já está pronta e esperando os dados que virão da Main!
        this.listaDeDespesas = new ArrayList<>();
    }
    // Método para guardar a despesa na lista
    public void adicionarDespesa(Despesa novaDespesa) {
        listaDeDespesas.add(novaDespesa);
        System.out.println("Despesa adicionada com sucesso no sistema!");
    }

    // Método para mostrar tudo que tem na lista
    public void listarDespesas() {
        // Primeiro a gente checa se a gaveta tá vazia pra não dar erro
        if (listaDeDespesas.isEmpty()) {
            System.out.println("Ainda não há despesas cadastradas.");
        } else {
            System.out.println("\n--- Lista de Gastos ---");
            // Esse é o jeito moderno de percorrer a lista e imprimir cada item
            for (Despesa d : listaDeDespesas) {
                System.out.println(d.toString());
            }
        }
    }
    public double calcularTotal() {
        double total = 0.0;

        // Para cada despesa "d" dentro da "listaDeDespesas"...
        for (Despesa d : listaDeDespesas) {
            // Pega o valor daquela despesa e joga no bolo do total
            total = total + d.getValor();
        }

        // Devolve o valor final somado
        return total;
    }
}
