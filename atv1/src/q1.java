 import java.util.Scanner;
    public class q1 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Digte seu nome:");
            String nome = sc.nextLine();
            System.out.println("Digte sua idade:");
            int idade = sc.nextInt();
            System.out.println("Olá "+nome+",você tem: "+idade +" anos.");
        }
    }

