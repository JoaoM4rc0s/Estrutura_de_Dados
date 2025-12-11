package hash_futebol;

public class Main {
    public static void main(String[] args) {
        Time t1 = new Time(012345, "Cruzeiro", 1921, "Pedrinho", "Leo Jardim");
        Time t2 = new Time(012346, "São Paulo", 1900, "Juvenal", "Crespo");
        Time t3 = new Time(012347, "Palmeiras", 1913, "Leila", "Abel");
        Time t4 = new Time(01234, "Gremio", 1912, "Renata", "Renato Gaucho");
        Time t5 = new Time(01235, "Fluminense", 1908, "Ramon", "Mano Meneses");

        HashTable h = new HashTable();

        h.put(t1);
        h.put(t2);
        h.put(t3);
        h.put(t4);
        h.put(t5);

        h.status();

        h.remove(01234);

        System.out.println("--------------------------------------------------");

        h.status();
    }
}
