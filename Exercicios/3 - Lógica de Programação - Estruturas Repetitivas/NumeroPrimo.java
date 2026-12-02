import java.util.Scanner;

public class NumeroPrimo {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        int n = sc.nextInt();

        boolean primo = true;

        if (n < 2) primo = false;
        else {
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    primo = false;
                    break;
                }
            }
        }
        System.out.println(primo ? "Primo" : "Não primo");
    }
}

