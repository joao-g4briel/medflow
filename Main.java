import java.util.Scanner;

public class Main {

    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in);
        PacienteDAO pacienteDAO = new PacienteDAO();

        int opcao;

        do {
            System.out.println("\n==== PRONTUÁRIO ELETRÔNICO ====");
            System.out.println("1. Cadastrar Paciente");
            System.out.println("2. Listar Pacientes");
            System.out.println("3. Buscar Paciente por CPF");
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
                    Paciente paciente = new Paciente(nome, cpf, idade);
                    pacienteDAO.cadastrar(paciente);
                    break;
                case 2:
                    for (Paciente p : pacienteDAO.listarTodos()) {
                        System.out.println("ID: " + p.getId());
                        System.out.println("Nome: " + p.getNome());
                        System.out.println("CPF: " + p.getCpf());
                        System.out.println("Idade: " + p.getIdade());
                        System.out.println("----------------------");
                    }
                    break;
                case 3:
                    System.out.print("Digite o CPF: ");
                    String cpfBusca = scanner.nextLine();

                    Paciente pacienteEncontrado = pacienteDAO.buscarPorCpf(cpfBusca);

                    if (pacienteEncontrado != null) {
                        System.out.println("\n=== PACIENTE ENCONTRADO ===");
                        System.out.println("ID: " + pacienteEncontrado.getId());
                        System.out.println("Nome: " + pacienteEncontrado.getNome());
                        System.out.println("CPF: " + pacienteEncontrado.getCpf());
                        System.out.println("Idade: " + pacienteEncontrado.getIdade());
                    } else {
                        System.out.println("Paciente não encontrado.");
                    }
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
