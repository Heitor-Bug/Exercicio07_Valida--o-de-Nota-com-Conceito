// Nome: Heitor Afonso Vieira de Almeida
// Matrícula: 1261947346

import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);
        double nota = -1;

        while (nota < 0 || nota > 100) {
            System.out.println("Digite a nota (0 a 100): ");
            nota = leia.nextDouble();
            if (nota < 0 || nota > 100) {
                System.out.println("Nota inválida. Tente novamente.");
            }
        }

        if (nota >= 90) {
            System.out.println("Conceito: A");
            System.exit(0);
        }

        if (nota >= 75 && nota < 90) {
            System.out.println("Conceito: B");
            System.exit(0);
        }

        if (nota >= 60 && nota < 75) {
            System.out.println("Conceito: C");
            System.exit(0);
        }

        if (nota < 60) {
            System.out.println("Conceito: D (Reprovado)");
            System.exit(0);
        }
    }
}
