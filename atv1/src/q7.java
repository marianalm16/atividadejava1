import java.util.Scanner;

public class q7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um nome para usuario:");
        String nome = sc.nextLine();
        System.out.println("Digite um senha:");
        int senha = sc.nextInt();
        if(nome.equals("admin") && senha == 1234){
            System.out.println("Login bem-sucedido");
        }
        else {
            System.out.println("usuario e senha incorretos.");
        }

    }
}
