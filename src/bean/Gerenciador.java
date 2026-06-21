package bean;

import java.util.ArrayList;

public class Gerenciador {
    private ArrayList<Despesa> listaDeDespesas;
    public Gerenciador() {
        this.listaDeDespesas = new ArrayList<>();
    }

    public void adicionarDespesa(Despesa novaDespesa) {
        listaDeDespesas.add(novaDespesa);
        System.out.println("Despesa adicionada com sucesso no sistema!");
    }

    public void listarDespesas() {
        if (listaDeDespesas.isEmpty()) {
            System.out.println("Ainda não há despesas cadastradas.");
        } else {
            System.out.println("\n--- Lista de Gastos ---");
            for (Despesa d : listaDeDespesas) {
                System.out.println(d.toString());
            }
        }
    }
    public double calcularTotal() {
        double total = 0.0;
        for (Despesa d : listaDeDespesas) {
            total = total + d.getValor();
        }
        return total;
    }
}
