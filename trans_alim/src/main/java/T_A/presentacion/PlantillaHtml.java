package T_A.presentacion;

import java.awt.Desktop;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Utilidades compartidas por todas las clases XxxSalida:
 * arma las piezas HTML, rellena plantilla_generica.html y abre el resultado en el navegador.
 */
public class PlantillaHtml {

    public static String escapar(String valor) {
        if (valor == null) {
            return "";
        }
        return valor
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }

    public static String tarjeta(String etiqueta, String valor) {
        return "<div class=\"tarjeta\"><span>" + escapar(etiqueta) + "</span><strong>"
                + escapar(valor) + "</strong></div>";
    }

    public static String th(String texto, boolean numerico) {
        return "<th" + (numerico ? " class=\"num\"" : "") + ">" + escapar(texto) + "</th>";
    }

    public static String badge(String texto, String clase) {
        return "<span class=\"badge " + clase + "\">" + escapar(texto) + "</span>";
    }

    public static void generar(String rutaPlantilla, String rutaSalida, String titulo,
                               String tarjetas, String encabezados, String filas) {
        try {
            String plantilla = Files.readString(Path.of(rutaPlantilla), StandardCharsets.UTF_8);

            String htmlFinal = plantilla
                    .replace("{{TITULO}}", escapar(titulo))
                    .replace("{{TARJETAS}}", tarjetas)
                    .replace("{{ENCABEZADOS}}", encabezados)
                    .replace("{{FILAS_TABLA}}", filas);

            Path salida = Path.of(rutaSalida);
            if (salida.getParent() != null) {
                Files.createDirectories(salida.getParent());
            }
            Files.writeString(salida, htmlFinal, StandardCharsets.UTF_8);
            System.out.println("HTML generado en: " + salida.toAbsolutePath());

            abrirEnNavegador(salida);
        } catch (Exception e) {
            throw new RuntimeException("Error al generar el HTML desde la plantilla", e);
        }
    }

    private static void abrirEnNavegador(Path archivo) {
        Path rutaAbsoluta = archivo.toAbsolutePath();
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(rutaAbsoluta.toUri());
                return;
            }
        } catch (Exception ignored) {
        }

        try {
            new ProcessBuilder("cmd", "/c", "start", "", rutaAbsoluta.toString()).start();
        } catch (Exception e) {
            System.out.println("No se pudo abrir automáticamente: " + e.getMessage());
        }
    }
}
