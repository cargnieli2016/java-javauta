package contabancaria;

public class Agencia {
    public static void main(String[] args) {
        ContaBancaria minhaConta = new ContaBancaria("Doni", 1500);
        System.out.println("O titular é " + minhaConta.getTitular() + " e o saldo é de R$ " + minhaConta.getSaldo());

        minhaConta.setTitular("DoniZet");
        minhaConta.setSaldo(minhaConta.getSaldo() + 500);

        String titularConta = minhaConta.getTitular();
        double saldoFinal = minhaConta.getSaldo();

        System.out.println("Titular: " + titularConta + ", com saldo final de R$ " + saldoFinal);

        ContaBancaria contaMinhaMae = new ContaBancaria("Maria");
        System.out.println("Titular: " + contaMinhaMae.getTitular() + ", com saldo final de R$ " + contaMinhaMae.getSaldo());
    }
}
