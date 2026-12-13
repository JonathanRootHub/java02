package T_A;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class App {

    public static void main(String[] args) {
        try {
            GestorMensajes.habilitarArchivoExterno("logs/estado_ejecucion.log");

            Path rutaJson = Path.of(Validador.textoNoVacio("src/main/java/T_A/tipo_alimento.json", "rutaJson"));
            if (!Files.exists(rutaJson)) {
                throw new ExcepcionProyecto("TipoAlimento", "No existe el archivo: " + rutaJson.toAbsolutePath());
            }

            String json = Validador.textoNoVacio(Files.readString(rutaJson), "contenidoJson");
            int total = mostrarAlimentosEnConsola(json);

            GestorMensajes.info("ESTADO: Ejecución completada correctamente. Registros procesados: " + total);

        } catch (ExcepcionProyecto e) {
            GestorMensajes.error("[" + e.getEntidad() + "] " + e.getMessage(), e);
        } catch (Exception e) {
            GestorMensajes.error("[General] Error al procesar el JSON: " + e.getMessage(), e);
        }
    }

    private static int mostrarAlimentosEnConsola(String json) {
        Matcher bloques = Pattern.compile("\\{[^\\{\\}]*\\}").matcher(json);
        String nl = System.lineSeparator();
        int num = 0;

        GestorMensajes.info("=== RESUMEN DE TIPOS DE ALIMENTO ===");

        while (bloques.find()) {
            String b = bloques.group();
            if (!b.contains("\"codigo\"")) {
                continue;
            }

            String codigo = leerTexto(b, "codigo");
            String nombre = leerTexto(b, "nombre");
            String categoria = leerTexto(b, "categoria");
            String unidad = leerTexto(b, "unidad_medida");
            String proveedor = leerTexto(b, "proveedor");
            double precio = leerNumero(b, "precio");
            int stock = (int) leerNumero(b, "stock_disponible");
            boolean frio = Boolean.parseBoolean(leerValor(b, "requiere_refrigeracion", false));

            GestorMensajes.info(
                nl + "#" + (++num) + " - " + nombre + " (" + codigo + ")"
                + nl + "  Categoría: " + categoria + " | Proveedor: " + proveedor
                + nl + "  Precio: $" + precio + "/" + unidad + " | Stock: " + stock + " | Frío: " + (frio ? "Sí" : "No")
            );
        }

        if (num == 0) {
            throw new ExcepcionProyecto("TipoAlimento", "El JSON no contiene alimentos válidos.");
        }
        return num;
    }

    private static String leerTexto(String bloque, String clave) {
        return Validador.textoNoVacio(leerValor(bloque, clave, true), clave);
    }

    private static double leerNumero(String bloque, String clave) {
        return Validador.noNegativo(Double.parseDouble(leerValor(bloque, clave, false)), clave);
    }

    private static String leerValor(String bloque, String clave, boolean entreComillas) {
        String regex = entreComillas
            ? "\"" + clave + "\"\\s*:\\s*\"([^\"]*)\""
            : "\"" + clave + "\"\\s*:\\s*([^,\\s\\}]+)";
        Matcher m = Pattern.compile(regex).matcher(bloque);
        if (!m.find()) {
            throw new ExcepcionProyecto("TipoAlimento", "Falta el campo '" + clave + "'.");
        }
        return m.group(1);
    }
}