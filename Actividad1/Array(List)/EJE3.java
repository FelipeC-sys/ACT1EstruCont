import java.util.ArrayList;

public class EJE3 {
    public static void main(String[] args) {

        ArrayList<String> nombres = new ArrayList<>();

        nombres.add("Carlos");
        nombres.add("Maria");

        for (String nombre : nombres) {
            System.out.println(nombre);
        }
    }
}