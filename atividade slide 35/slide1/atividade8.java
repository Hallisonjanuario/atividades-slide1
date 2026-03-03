public class atividade8 {
    public static void main(String[] args) {

        double num1 = 12;
        double num2 = 4;
        char operador = '*'; 

        switch (operador) {
            case '+':
                System.out.println("Resultado: " + (num1 + num2));
                break;
            case '-':
                System.out.println("Resultado: " + (num1 - num2));
                break;
            case '*':
                System.out.println("Resultado: " + (num1 * num2));
                break;
            case '/':
                if (num2 != 0) {
                    System.out.println("Resultado: " + (num1 / num2));
                } else {
                    System.out.println("Erro: Divisão por zero");
                }   break;
            default:
                System.out.println("Operador inválido");
                break;
        }
    }
}


