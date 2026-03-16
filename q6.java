import java.util.Scanner;
public class q6 {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Digite o peso: ");
            double peso = sc.nextDouble();

            System.out.print("Digite a altura: ");
            double altura = sc.nextDouble();

            double imc = peso / (altura * altura);

            System.out.println("IMC: " + imc);

            if (imc < 18.5) {
                System.out.println("Abaixo do peso");
            }
            else if (imc >= 18.5 && imc < 25) {
                System.out.println("Peso normal");
            }
            else if (imc >= 25 && imc < 30) {
                System.out.println("Sobrepeso");
            }
            else {
                System.out.println("Obeso");
            }

            sc.close();
        }
    }
