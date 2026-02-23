import java.util.Scanner;

public class TreinandoVariaveis {
    public static void main(String[] args) {
        System.out.println("Seja Bem-Vindo");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu nome completo:");
        String nome = scanner.nextLine();
        System.out.println("Digite seu cpf:");
        String cpf = scanner.nextLine();
        System.out.println("Digite sua idade:");
        int idade = scanner.nextInt();
        System.out.println("Digite seu peso:");
        double peso = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Digite seu estado civil:");
        String estado_civil = scanner.nextLine();
        scanner.close();

        System.out.println("Nome: "+ nome);
        System.out.println("Cpf: "+ cpf);
        System.out.println("Idade: "+ idade);
        System.out.println("Peso: "+ peso);
        System.out.println("Estado civil: "+ estado_civil);
    }
}