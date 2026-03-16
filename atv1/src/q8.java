import java.util.Scanner;

public class q8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Escolha um tipo de combustivel: G para gasolina, A para alccol.");
        String combustivel = sc.nextLine();
        System.out.println("Qual sera a quantidade (fale em litros:");
        int quantidade = sc.nextInt();
        var gasolina = 5.50;
        var alcool = 4.00;
    }
}
