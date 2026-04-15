// Nome: Gabriel Vitor Sardinha da Costa
// Disciplina: Programação Orientada a Objetos I
// Exercício: 2

import java.util.Scanner;

public class ExercícioÓleo2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double raioBase, alturaLata, volumeCalculado;

        // Entrada
        System.out.println("Digite o raio da lata: ");
        raioBase = Double.parseDouble(sc.nextLine());

        System.out.println("Digite a altura da lata: ");
        alturaLata = Double.parseDouble(sc.nextLine());

        // Processamento
        volumeCalculado = 3.14159 * raioBase * raioBase * alturaLata;

        // Saída
        System.out.println("\n=== RESULTADO ===");
        System.out.println("Volume da lata: " + volumeCalculado);
    }
}