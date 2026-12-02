import java.util.Scanner;

public class PotenciaDeUmNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a base ");
        int b = sc.nextInt();
        System.out.print("Digite a expoente ");
        int e = sc.nextInt();
        long pot = 1;
        for (int i = 1; i <= e; i++) {
            pot *= b;
        }
        System.out.println("A base " + b + " com o expoente " + e + " dá " + pot);
    }
}


