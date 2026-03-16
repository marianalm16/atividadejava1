
import java.util.Scanner;

public class q13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String senha;
        boolean valida = false;

        while (!valida) {
            System.out.print("Digite uma senha forte: ");
            senha = sc.nextLine();

            boolean temNumero = false;
            boolean temMaiuscula = false;

            if (senha.length() < 8) {
                System.out.println("A senha deve ter no mínimo 8 caracteres.");
                continue;
            }

            for (int i = 0; i < senha.length(); i++) {
                char c = senha.charAt(i);

                if (Character.isDigit(c)) {
                    temNumero = true;
                }

                if (Character.isUpperCase(c)) {
                    temMaiuscula = true;
                }
            }

            if (!temNumero) {
                System.out.println("A senha deve conter pelo menos 1 número.");
            }

            if (!temMaiuscula) {
                System.out.println("A senha deve conter pelo menos 1 letra maiúscula.");
            }

            if (temNumero && temMaiuscula) {
                valida = true;
                System.out.println("Senha cadastrada com sucesso!");
            }
        }

        sc.close();
    }
}
