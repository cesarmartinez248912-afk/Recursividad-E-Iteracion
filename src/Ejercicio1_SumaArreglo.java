public class Ejercicio1_SumaArreglo {

    // Versión iterativa
    public static int sumaIterativa(int[] arr) {
        int suma = 0;
        for (int num : arr) {
            suma += num;
        }
        return suma;
    }

    // Versión recursiva
    public static int sumaRecursiva(int[] arr, int indice) {
        // Caso base: si llegamos al final del arreglo
        if (indice == arr.length) return 0;
        // Caso recursivo: elemento actual + suma del resto
        return arr[indice] + sumaRecursiva(arr, indice + 1);
    }
}
