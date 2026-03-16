import java.util.Scanner;

public class q5 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o primeiro numero:");
        int n1 = sc.nextInt();
        System.out.println("Digite o segundo numero:");
        int n2 = sc.nextInt();
        System.out.println("Digite o terceiro numero:");
        int n3 = sc.nextInt();
        int maior = n1;
        if (n2 > maior){
            maior = n2;
        }
        if(n3 > maior){
            maior = n3;
        }
        System.out.println("O maior numero é:"+ maior);
    }
}