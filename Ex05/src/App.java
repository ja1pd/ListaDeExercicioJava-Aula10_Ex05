import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        ContaBancaria conta = new ContaBancaria();

        System.out.println("Titular da conta: ");
        conta.titular = scanner.nextLine();

        System.out.println("Número da conta: ");
        conta.numeroConta = scanner.nextLine();

        conta.saldo = 0;

        System.out.println("Valor para depósito: ");
        conta.depositar(scanner.nextDouble());

        System.out.println("Valor para saque: ");
        conta.sacar(scanner.nextDouble());

        conta.exibirExtrato();

        scanner.close();
    }
}
