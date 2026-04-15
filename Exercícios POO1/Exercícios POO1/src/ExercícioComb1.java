// Nome: Gabriel Vitor Sardinha da Costa
// Disciplina: Programação Orientada a Objetos I
// Exercício: 1

import java.util.Scanner;

public class ExercícioComb1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double tempoViagem, velocidadeMedia, distanciaPercorrida, litrosGastos;

        // Entrada de dados
        System.out.println("Digite o tempo da viagem (em horas): ");
        tempoViagem = Double.parseDouble(sc.nextLine());

        System.out.println("Digite a velocidade media (km/h): ");
        velocidadeMedia = Double.parseDouble(sc.nextLine());

        // Processamento
        distanciaPercorrida = tempoViagem * velocidadeMedia;
        litrosGastos = distanciaPercorrida / 12;

        // Saída
        System.out.println("\n=== RESULTADO DA VIAGEM ===");
        System.out.println("Tempo gasto: " + tempoViagem);
        System.out.println("Velocidade media: " + velocidadeMedia);
        System.out.println("Distancia percorrida: " + distanciaPercorrida);
        System.out.println("Litros gastos: " + litrosGastos);
    }
}