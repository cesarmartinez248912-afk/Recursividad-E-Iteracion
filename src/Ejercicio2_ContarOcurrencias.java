public class Ejercicio2_ContarOcurrencias {

    // Versión iterativa
    public static int contarIterativa(int[] arr, int x) {
        int contador = 0;
        for (int n : arr) {
            if (n == x) contador++;
        }
        return contador;
    }

    // Versión recursiva
    public static int contarRecursiva(int[] arr, int x, int indice) {
        // Caso base: si llegamos al final
        if (indice == arr.length) return 0;
        // Caso recursivo: (coincidencia ? 1 : 0) + llamada al resto
        return (arr[indice] == x ? 1 : 0) + contarRecursiva(arr, x, indice + 1);
    }
}
