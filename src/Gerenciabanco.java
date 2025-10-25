import java.util.Scanner;

public class Gerenciabanco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe seu nome:");
        String nome = sc.nextLine();
        System.out.println("Informe seu sobrenome:");
        String sobrenome = sc.nextLine();
        System.out.println("Informe seu cpf:");
        String cpf = sc.nextLine();

        com.mycompany.gerenciabanco.Cliente cliente = new com.mycompany.gerenciabanco.Cliente (nome, sobrenome, cpf);

        boolean continuar = true;
        while(continuar) {
            System.out.println("Escolha uma das opções abaixo");
            System.out.println("1- Ver saldo");
            System.out.println("2- realizar depósito");
            System.out.println("3- realizar saque");
            System.out.println("4- encerrar operação");

            int escolha = sc.nextInt();
            switch (escolha) {
                case 1:
                    cliente.Consultarsaldo();
                    break;
                case 2:
                    System.out.println("Informe o valor a ser depositado");
                    double valordeposito = sc.nextDouble();
                    cliente.Depositar(valordeposito);
                    break;
                case 3:
                    System.out.println("Informe o valor a ser sacado:");
                    double valorSaque = sc.nextDouble();
                    cliente.sacar(valorSaque);
                    break;
                case 4:
                    continuar = false;
                    System.out.println("Encerrando a operação, até breve");
                    break;
                default:
                    System.out.println("Opção invalida, tente novamente");
            }
        }
        sc.close();
    }
}
