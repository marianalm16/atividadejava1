import java.util.Scanner;

public class q3 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um primeiro numero:");
        double numero1 = sc.nextDouble();
        System.out.println("Digite o segundo numero:");
        double numero2 = sc.nextDouble();
        System.out.println("Digite a operação(+,-, *, /)");
        String operacao = sc.next();

        switch(operacao) {
            case "+":
                System.out.println("O seu resultado é:"+ (numero1 + numero2));
                break;
            case "-":
                System.out.println("O seu resultado é:"+ (numero1 - numero2));
                break;
            case "*":
                System.out.println("O seu resultado é:"+ (numero1 * numero2));
                break;
            case "/":
                if(numero2 != 0) {
                    System.out.println("O seu resultado é:" + (numero1 / numero2));
                } else{
                    System.out.println("Impossivel");
                }
                break;
            default:
                System.out.println("Opcao invalida!");


            }

        }
    }

