import java.util.Scanner;

public class Main {

    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in);
        SistemaProntuario sistema = new SistemaProntuario();

        int opcao;

        do {
            System.out.println("\n==== PRONTUÁRIO ELETRÔNICO ====");
            System.out.println("1. Cadastrar Paciente");
            System.out.println("2. Listar Pacientes");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("CPF: ");
                    String cpf = scanner.nextLine();
                    System.out.print("Idade: ");
                    int idade = scanner.nextInt();
                    scanner.nextLine(); 
                    sistema.cadastrarPaciente(nome, cpf, idade);
                    break;
                case 2:
                    sistema.listarPacientes();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();

    }
    
}
