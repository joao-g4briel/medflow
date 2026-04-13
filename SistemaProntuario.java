import java.util.ArrayList;

public class SistemaProntuario {
    ArrayList<Paciente> pacientes = new ArrayList<>();

        public void cadastrarPaciente(String nome, String cpf, int idade) {
            Paciente novoPaciente = new Paciente(nome, cpf, idade);
            pacientes.add(novoPaciente);
            System.out.println("Paciente cadastrado com sucesso.");
        }

        public void listarPacientes() {
            if (pacientes.isEmpty()) {
                System.out.println("Nenhum paciente cadastrado.");
                return;
            } 
            
        }
}
