package T_A;

import java.nio.file.Files;
import java.nio.file.Path;

public class App {
    public static void main(String[] args) {
        try {
            Path rutaJson = Path.of("src/main/java/T_A/tipo_alimento.json");
            String contenido = Files.readString(rutaJson);

            System.out.println("=== CONTENIDO DE tipo_alimento.json ===");
            System.out.println(contenido);
        } catch (Exception e) {
            System.out.println("Error al leer el JSON: " + e.getMessage());
        }
    }
}