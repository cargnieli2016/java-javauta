import java.util.Scanner;

public class TabuadaDeUmNumero {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número para a tabuada");

        int n = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " X " + i + " = " + (n * i));
        }
    }
}
