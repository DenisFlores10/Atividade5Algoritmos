package ConceitoDeLoops;

import java.util.Scanner;

public class Senhas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String senhaCorreta = "1234";
        int tentativas = 0;
        int maxTentativas = 3;
        String senha = "";

        while (tentativas < maxTentativas) {
            System.out.print("Senha: ");
            senha = scanner.nextLine();

            if (senha.equals(senhaCorreta)) {
                System.out.println("Acesso permitido");
                break;
            } else {
                tentativas++;
            }
        }

        if (tentativas == maxTentativas && !senha.equals(senhaCorreta)) {
            System.out.println("Acesso bloqueado");
        }

        scanner.close();
    }
}
