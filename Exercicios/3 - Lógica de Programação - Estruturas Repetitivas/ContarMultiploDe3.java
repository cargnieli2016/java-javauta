import java.util.Scanner;

public class ContarMultiploDe3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um numero para ver o multiplos de 3 ");
        int n = sc.nextInt();
        int cont = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0) cont++;
        }
        System.out.println("O número " + n + " é multiplos de " + cont);
    }
}
