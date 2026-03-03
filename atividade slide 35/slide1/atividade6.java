public class atividade6 {
    public static void main(String[] args) {
  int a = 10;
        int b = 25;
        int c = 15;

        int maior = a;

        if (b > maior) {
            maior = b;
        }

        if (c > maior) {
            maior = c;
        }

        System.out.println("O maior número é: " + maior);
    }
}

