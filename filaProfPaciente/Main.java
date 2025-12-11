package filaProfPaciente;

public class Main {
    public static void main(String[] args) {
        Professor p1 = new Professor(1, "Antonio");
        Professor p2 = new Professor(2, "Leo");
        Professor p3 = new Professor(3, "Loham");
        Professor p4 = new Professor(4, "Rossini");

        Paciente pa1 = new Paciente(1, "João", "Verde");
        Paciente pa2 = new Paciente(1, "Maria", "Vermelho");
        Paciente pa3 = new Paciente(1, "Louise", "Amarelo");
        Paciente pa4 = new Paciente(1, "Marcos", "Verde");

        FilaPaciente paciente = new FilaPaciente();
        FilaProf professor = new FilaProf();

        paciente.enfileirar(pa1);
        paciente.enfileirar(pa2);
        paciente.enfileirar(pa3);
        paciente.enfileirar(pa4);

        professor.enfileirar(p1);
        professor.enfileirar(p2);
        professor.enfileirar(p3);
        professor.enfileirar(p4);

        System.out.println("Lista de pacientes:");
        while (!paciente.isVazia()) {
            try {
                System.out.println(paciente.desenfileirar().nome);
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
        System.out.println("---------------------------------------------");

        System.out.println("Lista de professores:");
        while (!professor.isVazia()) {
            try {
                System.out.println(professor.desenfileirar().nome);
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }
}
