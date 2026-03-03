import java.util.Random;
import java.util.Scanner;

public class atividade16 {
     public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numeroAleatorio = random.nextInt(100) + 1; // 1 a 100
        int palpite;
        int tentativas = 0;

        System.out.println("=== Jogo de Adivinhação ===");
        System.out.println("Tente adivinhar o número entre 1 e 100.");

        do {
            System.out.print("Digite seu palpite: ");
            palpite = scanner.nextInt();
            tentativas++;

            if (palpite < numeroAleatorio) {
                System.out.println("O número é maior!");
            } else if (palpite > numeroAleatorio) {
                System.out.println("O número é menor!");
            } else {
                System.out.println("Parabéns! Você acertou o número em " + tentativas + " tentativas.");
            }

        } while (palpite != numeroAleatorio);

        scanner.close();
    }
}

