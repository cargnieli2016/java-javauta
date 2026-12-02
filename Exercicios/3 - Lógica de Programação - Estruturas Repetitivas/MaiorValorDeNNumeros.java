import java.util.Scanner;

public class MaiorValorDeNNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a quantidade números que você vai entrar: ");
        int n = sc.nextInt();

        int maior = Integer.MIN_VALUE;

        for (int i = 1; i <= n; i++) {
            int v = sc.nextInt();
            if (v > maior) maior = v;
        }
        System.out.println("O maior número digitado foi " + maior);
        sc.close();
    }
}

