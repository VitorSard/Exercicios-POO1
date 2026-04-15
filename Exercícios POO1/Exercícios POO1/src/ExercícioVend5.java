// Nome: Gabriel Vitor Sardinha da Costa
// Disciplina: Programação Orientada a Objetos I
// Exercício: 5

import java.util.Scanner;

public class ExercícioVend5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String codigoVendedor;
        double salarioFixo, totalVendas, percentualComissao, salarioFinal;

        // Entrada
        System.out.println("Digite o codigo do vendedor: ");
        codigoVendedor = sc.nextLine();

        System.out.println("Digite o salario fixo: ");
        salarioFixo = Double.parseDouble(sc.nextLine());

        System.out.println("Digite o total de vendas (em reais): ");
        totalVendas = Double.parseDouble(sc.nextLine());

        System.out.println("Digite o percentual de comissao (%): ");
        percentualComissao = Double.parseDouble(sc.nextLine());

        // Processamento
        salarioFinal = salarioFixo + (totalVendas * percentualComissao / 100);

        // Saída
        System.out.println("\n=== RESULTADO ===");
        System.out.println("Codigo do vendedor: " + codigoVendedor);
        System.out.println("Salario final: " + salarioFinal);
    }
}