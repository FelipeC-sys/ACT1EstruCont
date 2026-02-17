package Hashmap;

import java.util.HashMap;

public class EJER3 {
    public static void main(String[] args) {

        HashMap<String, Integer> notas = new HashMap<>();

        notas.put("Ana", 90);
        notas.put("Luis", 80);

        for (String clave : notas.keySet()) {
            System.out.println(clave + " : " + notas.get(clave));
        }
    }
}