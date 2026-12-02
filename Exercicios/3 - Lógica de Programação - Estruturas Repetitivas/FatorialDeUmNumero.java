import java.util.Scanner;

public class FatorialDeUmNumero {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero para calcular o fatorial ");
        int n = sc.nextInt();

        long fat = 1;

        for (int i = 1; i <= n; i++) {
            fat *= i;
        }
        System.out.println("Fatorial de " + n + " é " + fat);
        sc.close();
    }
}
