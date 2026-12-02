import java.util.Scanner;

public class ContarDeUmAteN {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um numero inteiro : ");

        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }

    }
}
