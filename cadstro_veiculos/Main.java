package cadstro_veiculos;

public class Main {
    public static void main(String[] args) {
        ListaEncadeada list = new ListaEncadeada();

        Veiculo v1 = new Veiculo("JM2M25", "Ferrari", "f40", 200.000);
        Veiculo v2 = new Veiculo("JC2M25", "Ferrari", "f41", 200.000);
        Veiculo v3 = new Veiculo("JB2M25", "Ferrari", "f42", 200.000);
        Veiculo v4 = new Veiculo("JJ2M25", "Ferrari", "f43", 200.000);
        Veiculo v5 = new Veiculo("JA2M25", "Ferrari", "f44", 200.000);
        Veiculo v6 = new Veiculo("JE2M25", "Ferrari", "f45", 200.000);

        list.addInicio(v1);
        list.addInicio(v2);
        list.addFim(v4);
        list.addFim(v5);
        list.addFim(v6);
        list.addMeio(v3,3);

        System.out.println(list.getTamanho());

        list.getElementos();
    }
}
