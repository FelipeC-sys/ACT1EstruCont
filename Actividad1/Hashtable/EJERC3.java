package Hashtable;

import java.util.Hashtable;

public class EJERC3 {
    public static void main(String[] args) {

        Hashtable<String, String> agenda = new Hashtable<>();

        agenda.put("Juan", "12345");
        agenda.put("Ana", "67890");

        for (String clave : agenda.keySet()) {
            System.out.println(clave + " : " + agenda.get(clave));
        }
    }
}