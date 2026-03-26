package ConceitoDeLoops;

import java.util.Scanner;

public class Gorjeta {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double gorjeta;
        double total = 0;
        
        System.out.println("---- Calculadora de Gorjetas---");
        System.out.println("");
        System.out.print("Gorjeta: ");
        gorjeta = scanner.nextDouble();

        while (gorjeta != 0) {
            total += gorjeta;
            System.out.print("Gorjeta: ");
            gorjeta = scanner.nextDouble();
        }

        System.out.println("Valor recebido de gorjetas: " + total);

        scanner.close();
    }
}
