import java.util.Scanner;

public class NumerosParesAteN {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero: ");

        int n = sc.nextInt();

        for (int i = 0; i <= n; i += 2) {
            System.out.println(i);
        }
    }
}
