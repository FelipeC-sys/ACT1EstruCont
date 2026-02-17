package Hashtable;

import java.util.Hashtable;

public class EJERC2 {
    public static void main(String[] args) {

        Hashtable<String, String> agenda = new Hashtable<>();

        agenda.put("Juan", "12345");
        agenda.put("Ana", "67890");

        System.out.println(agenda.get("Juan"));
    }
}