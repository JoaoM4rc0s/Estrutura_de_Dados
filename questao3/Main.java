package questao3;

public class Main {
    public static void main(String[] args) {
        Professor p1 = new Professor("Antonio");
        Professor p2 = new Professor("Loham");
        Professor p3 = new Professor("Thiago");
        Professor p4 = new Professor("Mayra");
        Professor p5 = new Professor("Leo");
        Professor p6 = new Professor("Elder");

        ListaProf list = new ListaProf();

        list.addInicio(p3);
        list.addFim(p5);
        list.addInicio(p2);
        list.addFim(p6);
        list.addMeio(2, p4);

        list.showLista();
    }
}
