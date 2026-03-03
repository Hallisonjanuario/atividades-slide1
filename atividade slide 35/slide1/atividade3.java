
public class atividade3 {

     public static void main(String[] args) throws Exception {

        double nota1 = 7.5;
        double nota2 = 6.0;
        double nota3 = 8.0;

        double media = (nota1 + nota2 + nota3) / 3;

        System.out.println("Media: " + media);

        if (media >= 7) {
            System.out.println("Aprovado");
        } else if (media >= 5) {
            System.out.println("Recuperacao");
        } else {
            System.out.println("Reprovado");
        }
    }
}
