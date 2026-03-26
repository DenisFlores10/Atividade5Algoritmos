package ConceitoDeLoops;

import java.util.Scanner;

public class Atendimento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int nota;
        int soma = 0;
        int quantidade = 0;
        
        System.out.println("----Sistema de Registro de Avaliações----");
        System.out.println("");
        System.out.print("Nota: ");
        nota = scanner.nextInt();

        while (nota != 0) {
            if (nota >= 1 && nota <= 5) {
                soma += nota;
                quantidade++;
            }

            System.out.print("Nota: ");
            nota = scanner.nextInt();
        }

        if (quantidade > 0) {
            double media = (double) soma / quantidade;
            System.out.println("Média das avaliações: " + media);
        } else {
            System.out.println("Nenhuma avaliação registrada");
        }

        scanner.close();
    }
}
