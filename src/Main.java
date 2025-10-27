public class Main {
    public static void main(String[] args) {
        System.out.println(" EJERCICIO 1: Suma de Arreglo ");
        int[] nums = {4, 2, 7, 1};
        System.out.println("Suma iterativa: " + Ejercicio1_SumaArreglo.sumaIterativa(nums));
        System.out.println("Suma recursiva: " + Ejercicio1_SumaArreglo.sumaRecursiva(nums, 0));

        System.out.println("\n EJERCICIO 2: Contar Ocurrencias ");
        int[] arr = {2, 4, 2, 8, 2, 3};
        int x = 2;
        System.out.println("Contar iterativa: " + Ejercicio2_ContarOcurrencias.contarIterativa(arr, x));
        System.out.println("Contar recursiva: " + Ejercicio2_ContarOcurrencias.contarRecursiva(arr, x, 0));

        System.out.println("\n EJERCICIO 3: Listar Archivos ");
        Ejercicio3_ListarArchivos.listarIterativo(".");
        System.out.println("\n Recursivo");
        Ejercicio3_ListarArchivos.listarRecursivo(".", 0);

        System.out.println("\n EJERCICIO 4: Invertir Cadena ");
        String texto = "hola";
        System.out.println("Iterativa: " + Ejercicio4_InvertirCadena.invertirIterativa(texto));
        System.out.println("Recursiva: " + Ejercicio4_InvertirCadena.invertirRecursiva(texto));

        System.out.println("\n EJERCICIO 5: Palíndromo ");
        int num = 12321;
        System.out.println("Iterativa: " + Ejercicio5_Palindromo.esPalindromoIterativo(num));
        System.out.println("Recursiva: " + Ejercicio5_Palindromo.esPalindromoRecursiva(num));
    }
}