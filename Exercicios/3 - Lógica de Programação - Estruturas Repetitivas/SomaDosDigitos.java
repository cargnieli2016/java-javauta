import java.util.Scanner;

public class SomaDosDigitos {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int soma = 0;
        while (n > 0) {
            soma += n % 10;
            n /= 10;
        }
        System.out.println(soma);
    }
}
