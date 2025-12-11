package filaProfPaciente;

public class No {
    No proximo;
    Professor prof;
    Paciente paciente;

    public No(Professor pro, No prox){
        this.prof = pro;
        this.proximo = prox;
    }

    public No(Paciente pac, No prox){
        this.paciente = pac;
        this.proximo = prox;
    }
}
