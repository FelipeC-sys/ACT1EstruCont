public class EJEM2 {
    public static void main(String[] args) {

        int[] numeros = { 1, 3, 5, 7 };
        int buscar = 5;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscar) {
                System.out.println("Número encontrado");
            }
        }
    }
}