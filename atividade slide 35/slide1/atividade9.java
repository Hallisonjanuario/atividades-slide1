public class atividade9 {
    public static void main(String[] args) {

        String usuarioCorreto = "hallison";
        String senhaCorreta = "1234";

        String usuarioDigitado = "hallison"; 
        String senhaDigitada = "1234";    

        if (usuarioDigitado.equals(usuarioCorreto) && senhaDigitada.equals(senhaCorreta)) {
            System.out.println("Acesso permitido");
        } else if (!usuarioDigitado.equals(usuarioCorreto) && senhaDigitada.equals(senhaCorreta)) {
            System.out.println("Acesso negado usuário");
        } else if (usuarioDigitado.equals(usuarioCorreto) && !senhaDigitada.equals(senhaCorreta)) {
            System.out.println("Acesso negado senha");
        } else {
            System.out.println("Acesso negado usuário e senha");
        }
    }
}

