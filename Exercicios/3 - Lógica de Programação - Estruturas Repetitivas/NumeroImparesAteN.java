import java.util.Scanner;

public class NumeroImparesAteN {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i += 2) {
            System.out.println(i);
            sc.close();
        }

    }
}
