public class Ejercicio5_Palindromo {

    // Iterativa
    public static boolean esPalindromoIterativo(int num) {
        String s = String.valueOf(num);
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }

    // Recursiva
    public static boolean esPalindromoRecursiva(int num) {
        String s = String.valueOf(num);
        return verificarRecursivo(s, 0, s.length() - 1);
    }

    // Función auxiliar recursiva
    private static boolean verificarRecursivo(String s, int i, int j) {
        // Caso base: índices se cruzan o son iguales
        if (i >= j) return true;
        // Caso recursivo: comparar extremos y avanzar
        if (s.charAt(i) != s.charAt(j)) return false;
        return verificarRecursivo(s, i + 1, j - 1);
    }
}
