import java.util.Scanner;

public class SomaDeNNumeros {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int num = sc.nextInt();

        int soma = 0;

        for (int i = 1; i <= num; i++) {
            soma += i;
        }
        System.out.println(soma);
    }
}
