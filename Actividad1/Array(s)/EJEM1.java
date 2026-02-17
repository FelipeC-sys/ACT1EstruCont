public class EJEM1 {
    public static void main(String[] args) {

        int[] numeros = { 2, 4, 6 };
        int suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            suma += numeros[i];
        }

        System.out.println("La suma es: " + suma);
    }
}