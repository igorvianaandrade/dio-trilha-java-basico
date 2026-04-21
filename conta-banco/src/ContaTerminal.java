import java.util.Locale;
import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("Olá, seja bem vindo ao Banco, vamos criar sua conta!");
        
        System.out.println("Digite o nome do cliente:");
        String nomeCliente = scanner.nextLine();
        
        System.out.println("Digite a agência:");
        String agencia = scanner.next();
        
        System.out.println("Digite o número da conta:");
        int numeroConta = scanner.nextInt();
        
        System.out.println("Digite o saldo:");
        double saldo = scanner.nextDouble();

        System.out.printf(
                "Olá %s, obrigado por criar uma conta em nosso banco, sua agência é %s, conta %d e seu saldo %.2f já está disponível para saque.",
                nomeCliente, agencia, numeroConta, saldo);

        scanner.close();

    }
    
}
