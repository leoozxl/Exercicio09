public class Exercicio4 {
    

        
    

    public static int contarPares(int[] array) {
        int contador = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                contador++;
            }
        }

        return contador;
    }
}