import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        int numeroConta;
        String numeroAgencia, nomeCliente;
        double saldoConta;

        System.out.println("Por favor, digite o número da agência: ");
        numeroAgencia = scanner.nextLine();


        System.out.println("Por favor, digite o número da conta: ");
        numeroConta = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Por favor, digite o nome do cliente: ");
        nomeCliente = scanner.nextLine();

        System.out.println("Por favor, digite o saldo da conta: ");
        saldoConta = scanner.nextDouble();

        System.out.println("Olá " + nomeCliente +", obrigado por criar uma conta em nosso banco, sua agência é " + numeroAgencia +", conta " + numeroConta +" e seu saldo " + saldoConta + " já está disponível para saque");

    }
}
