import java.io.File;
import java.util.LinkedList;
import java.util.Queue;

public class Ejercicio3_ListarArchivos {

    // Versión iterativa (usando cola)
    public static void listarIterativo(String ruta) {
        Queue<File> cola = new LinkedList<>();
        cola.add(new File(ruta));

        while (!cola.isEmpty()) {
            File actual = cola.poll();
            System.out.println(actual.getPath());

            if (actual.isDirectory()) {
                File[] hijos = actual.listFiles();
                if (hijos != null) {
                    for (File f : hijos) cola.add(f);
                }
            }
        }
    }

    // Versión recursiva
    public static void listarRecursivo(String ruta, int nivel) {
        File archivo = new File(ruta);
        if (!archivo.exists()) return;

        // Mostrar con sangría según nivel
        System.out.println("  ".repeat(nivel) + archivo.getName());

        // Caso base: si no es carpeta, detener
        if (archivo.isFile()) return;

        // Caso recursivo: explorar hijos
        File[] hijos = archivo.listFiles();
        if (hijos != null) {
            for (File f : hijos) {
                listarRecursivo(f.getPath(), nivel + 1);
            }
        }
    }
}
