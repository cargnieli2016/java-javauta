import java.util.Scanner;

public class QuantidadeDeDigitos {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int n = sc.nextInt();

        int numeroOriginal = n;

        int cont = 0;

        do {
            n /= 10;
            cont++;
        } while (n > 0);
        System.out.println("O número " + numeroOriginal + " tem " + cont + " digito(s)");
        sc.close();
    }
}
