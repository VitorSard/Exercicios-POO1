// Nome: Gabriel Vitor Sardinha da Costa
// Disciplina: Programação Orientada a Objetos I
// Exercício: 4

import java.util.Scanner;

public class ExercícioRealDol4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double valorEmReais, cotacaoDolar, valorConvertido;

        // Entrada
        System.out.println("Digite o valor em reais (R$): ");
        valorEmReais = Double.parseDouble(sc.nextLine());

        System.out.println("Digite a cotacao do dolar: ");
        cotacaoDolar = Double.parseDouble(sc.nextLine());

        // Processamento
        valorConvertido = valorEmReais / cotacaoDolar;

        // Saída
        System.out.println("\n=== RESULTADO ===");
        System.out.println("Valor convertido em dolares: " + valorConvertido);
    }
}