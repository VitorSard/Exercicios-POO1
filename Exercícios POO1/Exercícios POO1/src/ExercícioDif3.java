// Nome: Gabriel Vitor Sardinha da Costa
// Disciplina: Programação Orientada a Objetos I
// Exercício: 3

import java.util.Scanner;

public class ExercícioDif3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero1, numero2;
        int quadradoDaDiferenca, diferencaDosQuadrados;

        // Entrada
        System.out.println("Digite o primeiro numero: ");
        numero1 = Integer.parseInt(sc.nextLine());

        System.out.println("Digite o segundo numero: ");
        numero2 = Integer.parseInt(sc.nextLine());

        // Processamento
        quadradoDaDiferenca = (numero1 - numero2) * (numero1 - numero2);
        diferencaDosQuadrados = (numero1 * numero1) - (numero2 * numero2);

        // Saída
        System.out.println("\n=== RESULTADO ===");
        System.out.println("Quadrado da diferenca: " + quadradoDaDiferenca);
        System.out.println("Diferenca dos quadrados: " + diferencaDosQuadrados);
    }
}