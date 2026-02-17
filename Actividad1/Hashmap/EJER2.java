package Hashmap;

import java.util.HashMap;

public class EJER2 {
    public static void main(String[] args) {

        HashMap<String, Integer> notas = new HashMap<>();

        notas.put("Ana", 90);
        notas.put("Luis", 80);

        System.out.println(notas.get("Ana"));
    }
}