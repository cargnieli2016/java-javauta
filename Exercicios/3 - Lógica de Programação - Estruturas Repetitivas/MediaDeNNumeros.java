import java.util.Scanner;

public class MediaDeNNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos números serão calculados? : ");
        int n = sc.nextInt();

        double soma = 0;

        for (int i = 1; i <= n; i++) {
            soma += sc.nextDouble();
        }
        System.out.printf("%.2f", soma / n);

    }
}
