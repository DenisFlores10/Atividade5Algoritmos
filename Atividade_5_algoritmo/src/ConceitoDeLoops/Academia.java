package ConceitoDeLoops;

import java.util.Scanner;

public class Academia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int idade;
        int permitidos = 0;
        int negados = 0;
        
        System.out.println("----Sistema de Registro de Idade----");
        System.out.println("");
        System.out.print("Idade: ");
        idade = scanner.nextInt();

        while (idade != -1) {
            if (idade >= 16) {
                permitidos++;
            } else {
                negados++;
            }

            System.out.print("Idade: ");
            idade = scanner.nextInt();
        }

        System.out.println("Acessos permitidos: " + permitidos);
        System.out.println("Acessos negados: " + negados);

        scanner.close();
    }
}
