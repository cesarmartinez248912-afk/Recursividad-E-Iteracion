public class Ejercicio4_InvertirCadena {

    // Iterativa
    public static String invertirIterativa(String s) {
        StringBuilder invertida = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            invertida.append(s.charAt(i));
        }
        return invertida.toString();
    }

    // Recursiva
    public static String invertirRecursiva(String s) {
        // Caso base: cadena vacía o de 1 carácter
        if (s.length() <= 1) return s;
        // Caso recursivo: último + invertir(resto)
        return s.charAt(s.length() - 1) + invertirRecursiva(s.substring(0, s.length() - 1));
    }
}
