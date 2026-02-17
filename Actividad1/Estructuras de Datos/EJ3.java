public class EJ3 {

    public static void main(String[] args) {

        int[] numeros = { 5, 8, 3 };
        int mayor = numeros[0];

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }
        System.out.println("El número mayor es: " + mayor);
    }
}